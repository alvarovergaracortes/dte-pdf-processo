package com.alvaro.monitor;

import static java.nio.file.StandardWatchEventKinds.ENTRY_CREATE;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alvaro.domain.DTE;
import com.alvaro.factory.SystemOperatingFactory;
import com.alvaro.printer.SOPrintStrategy;
import com.alvaro.processor.PdfProcessor;
import com.alvaro.util.ExtractData;


public class FolderWatcher implements Runnable {

    private static final Logger logger = LoggerFactory.getLogger(FolderWatcher.class);
    private final Path folderToWatch;
    private final PdfProcessor pdfProcessor;
    private final SOPrintStrategy printService;

    public FolderWatcher(String folderPath) {
        this.folderToWatch = Paths.get(folderPath);
        this.pdfProcessor = new PdfProcessor();
        this.printService =  SystemOperatingFactory.getPrintService();
    }

    @Override
    public void run() {
        try (WatchService watchService = FileSystems.getDefault().newWatchService()) {
            folderToWatch.register(watchService, ENTRY_CREATE);
            logger.info("Observando carpeta: {}", folderToWatch);

            while (true) {
                WatchKey key = watchService.take();

                for (WatchEvent<?> event : key.pollEvents()) {
                    WatchEvent.Kind<?> kind = event.kind();
                    Path filename = (Path) event.context();

                    if (kind == ENTRY_CREATE && filename.toString().toLowerCase().endsWith(".pdf")) {
                        File nuevoPdf = folderToWatch.resolve(filename).toFile();
                        logger.info("Nuevo PDF detectado: {}", nuevoPdf.getName());

                        String texto = pdfProcessor.extraerTextoDesdePDF(nuevoPdf); 
                        //logger.info("valor texto:" + texto);
                        
                        DTE dte = ExtractData.convertStringToDTE(texto);
                        System.out.println("DTE: " + dte.toString());
                        
                        if (texto != null && !texto.isBlank()) {
                            logger.info("Enviando a impresión...");
                            this.printService.executePrinter(nuevoPdf.getAbsolutePath());
                        } else {
                            logger.warn("El archivo PDF no contiene texto o falló el procesamiento: {}", nuevoPdf.getName());
                        }
                    }
                }

                boolean valid = key.reset();
                if (!valid) {
                    break;
                }
            }
        } catch (IOException | InterruptedException e) {
            logger.error("Error en el watcher", e);
        }
    }
}