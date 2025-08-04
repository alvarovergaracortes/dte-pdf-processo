package com.alvaro;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.util.List;

import javax.print.PrintServiceLookup;
import javax.print.attribute.Attribute;
import javax.print.attribute.PrintServiceAttributeSet;

import org.cups4j.CupsClient;
import org.cups4j.CupsPrinter;
import org.cups4j.PrintJob;

public class TestPrint implements Printable {

    @Override
    public int print(Graphics g, PageFormat pf, int pageIndex) throws PrinterException {
        if (pageIndex > 0) {
            return Printable.NO_SUCH_PAGE;
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.translate(pf.getImageableX(), pf.getImageableY());
        g.drawString("Prueba de impresión desde Java", 100, 100);

        return Printable.PAGE_EXISTS;
    }
    
    public static void getStatusPrinter() {
    	javax.print.PrintService[] services = PrintServiceLookup.lookupPrintServices(null, null);

        for (javax.print.PrintService service : services) {
            System.out.println("Impresora: " + service.getName());

            PrintServiceAttributeSet attrs = service.getAttributes();
            for (Attribute attr : attrs.toArray()) {
                System.out.println(" - " + attr.getName() + ": " + attr.toString());
            }
        }
    }

    public static void main(String[] args) {
    	try {
			printerCUPS();
		} catch (Exception e) {
			e.printStackTrace();
		}
    	
    	getStatusPrinter();
    	
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setPrintable(new TestPrint());

        boolean doPrint = job.printDialog(); // Muestra diálogo de impresión

        if (doPrint) {
            try {
                job.print();
            } catch (PrinterException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void printerCUPS() throws Exception {
    	CupsClient client = new CupsClient("localhost", 631);
    	
    	List<CupsPrinter> printers = client.getPrinters();

    	if (printers.isEmpty()) {
    	    System.out.println("No se encontraron impresoras CUPS.");
    	    return;
    	}

    	for (CupsPrinter printer : printers) {
    	    System.out.println("Encontrada: " + printer.getName());
    	}

    	CupsPrinter printer = printers.get(0); // O busca por nombre específico
        
        PrintJob job = new PrintJob.Builder("test".getBytes())
                .jobName("Prueba desde cups4j")
                .build();
        printer.print(job);
    }
}
