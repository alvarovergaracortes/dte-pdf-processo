package com.alvaro.processor;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PdfProcessorTest {

    private PdfProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new PdfProcessor();
    }

    @Test
    void testExtraerTextoDesdePDF_ArchivoValido() {
        File file = new File("src/test/resources/sample.pdf"); // Asegúrate de tener este archivo
        String texto = processor.extraerTextoDesdePDF(file);
        assertNotNull(texto);
        assertFalse(texto.isEmpty());
    }

    @Test
    void testExtraerTextoDesdePDF_ArchivoNulo() {
        String texto = processor.extraerTextoDesdePDF(null);
        assertNull(texto);
    }

    @Test
    void testExtraerTextoDesdePDF_ArchivoInexistente() {
        File file = new File("no-existe.pdf");
        String texto = processor.extraerTextoDesdePDF(file);
        assertNull(texto);
    }
}