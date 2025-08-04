package com.alvaro.printer;

import java.awt.print.PrinterJob;
import java.io.File;

import javax.print.PrintServiceLookup;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.printing.PDFPageable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PrintServiceWindows implements SOPrintStrategy{
	private static final Logger logger = LoggerFactory.getLogger(PrintServiceWindows.class);

	@Override
	public void executePrinter(String filePath) {
		try (PDDocument document = PDDocument.load(new File(filePath))) {
            PrinterJob job = PrinterJob.getPrinterJob();
            javax.print.PrintService service = this.findPrinter();

            if (service != null) {
                job.setPrintService(service);
                job.setPageable(new PDFPageable(document));
                job.print();
                logger.info("PDF enviado a imprimir a {}", service.getName());
            } else {
                logger.warn("No se encontró impresora predeterminada.");
            }

        } catch (Exception e) {
            logger.error("Error al imprimir PDF", e);
        }
	}

	public javax.print.PrintService findPrinter() {
		// buscamos alguna impresora por defecto
		javax.print.PrintService defaultPrinter = PrintServiceLookup.lookupDefaultPrintService();
		System.out.println("impresora: " + defaultPrinter);

	    if (defaultPrinter != null) {
	        System.out.println("Usando impresora predeterminada: " + defaultPrinter.getName());
	        return defaultPrinter;
	    }
		
	    // Si no encuentra impreso por defecto, selecciona la primera que encuentra
	    javax.print.PrintService[] services = PrintServiceLookup.lookupPrintServices(null, null);
	    System.out.println("Impresoras disponibles:");
	    int c = 1;
	    for (javax.print.PrintService service : services) {
	        System.out.println(c + " - " + service.getName());
	        c++;
	    }
	    	    
	    return services.length > 0 ? services[0] : null;
	}

}
