package com.alvaro.processor;

import java.awt.image.BufferedImage; // Necesario para trabajar con imágenes
import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer; // Necesario para convertir páginas a imágenes
import org.apache.pdfbox.text.PDFTextStripper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Importaciones de Tess4J
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class PdfProcessor {

    private static final Logger logger = LoggerFactory.getLogger(PdfProcessor.class);

    private static final String TESSDATA_PATH = "/usr/share/tesseract-ocr/5/tessdata";

    public String extraerTextoDesdePDF(File pdfFile) {
        if (pdfFile == null || !pdfFile.exists()) {
            logger.error("Archivo PDF no válido o inexistente: {}", pdfFile);
            return null;
        }

        try (PDDocument document = PDDocument.load(pdfFile)) {
            // Intento 1: Extraer texto con PDFBox (para PDFs con texto seleccionable)
            PDFTextStripper stripper = new PDFTextStripper();
            String texto = stripper.getText(document).trim(); // Usar trim() para limpiar espacios
            
            
            if (texto == null || "".equals(texto)) {
                logger.warn("PDFBox no encontró texto. Intentando OCR con Tesseract para: {}", pdfFile.getName());
                texto = extraerTextoConOCR(document);
            }

            logger.info("archivo: " + pdfFile.getName() + " \n texto: " + texto);
            
            return texto;

        } catch (IOException e) {
            logger.error("Error al procesar el archivo PDF: {}", pdfFile.getName(), e);
            return null;
        }
    }

    private String extraerTextoConOCR(PDDocument document) {
        logger.info("extraerTextoConOCR..");
    	StringBuilder ocrText = new StringBuilder();
        try {
            ITesseract tesseract = new Tesseract();
            // Establece la ruta a la carpeta 'tessdata'
            tesseract.setDatapath(TESSDATA_PATH);
            // Establece el idioma (ej. "eng" para inglés, "spa" para español, "eng+spa" para ambos)
            tesseract.setLanguage("spa"); // Puedes configurar múltiples idiomas "eng+spa"

            // Opcional: Configuración para mejorar la precisión (experimenta)
            // tesseract.setPageSegMode(1); // 1 = Automatic page segmentation with OSD
            // tesseract.setOcrEngineMode(1); // 1 = Tesseract only, 2 = LSTM only, 3 = Tesseract + LSTM

            PDFRenderer pdfRenderer = new PDFRenderer(document);

            // Itera sobre cada página del PDF
            for (int page = 0; page < document.getNumberOfPages(); ++page) {
                logger.debug("Procesando página {} para OCR...", page + 1);
                // Renderiza la página como una imagen BufferedImage
                // Ajusta el DPI si el texto es muy pequeño o la calidad de imagen es baja (ej. 300 DPI)
                BufferedImage image = pdfRenderer.renderImageWithDPI(page, 300);

                System.out.println("Página " + (page + 1) + ": ancho=" + image.getWidth() + ", alto=" + image.getHeight());
                
                try {
                    // Realiza el OCR en la imagen de la página
                    String pageText = tesseract.doOCR(image);
                    ocrText.append(pageText).append("\n"); // Añade el texto de la página y un salto de línea
                } catch (TesseractException e) {
                    logger.error("Error de OCR en la página {}: {}", page + 1, e.getMessage());
                }
            }
            logger.info("Texto extraído con OCR correctamente.");
            return ocrText.toString().trim();

        } catch (Exception e) { // Captura cualquier excepción, incluyendo posibles problemas de Tesseract
            logger.error("Error general al realizar OCR: {}", e.getMessage(), e);
            return null;
        }
    }
}