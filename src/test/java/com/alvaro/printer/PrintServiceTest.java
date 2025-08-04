package com.alvaro.printer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class PrintServiceTest {

    @Test
    void testImprimirPDF_NoLanzaExcepcion() {
        PrintServiceLinux service = new PrintServiceLinux();
        assertDoesNotThrow(() -> service.executePrinter("src/test/resources/sample.pdf"));
    }
}