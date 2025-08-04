package com.alvaro.factory;

import com.alvaro.printer.PrintServiceLinux;
import com.alvaro.printer.PrintServiceMac;
import com.alvaro.printer.PrintServiceWindows;
import com.alvaro.printer.SOPrintStrategy;

/**
 * Clase que permite conocer el sistema operativo 
 */
public class SystemOperatingFactory {

	public static SOPrintStrategy getPrintService() {
		String osName = System.getProperty("os.name").toLowerCase();
		System.out.println("Sistema operativo: " + osName);

        if (osName.contains("win")) {
            return new PrintServiceWindows();
        } else if (osName.contains("mac")) {
            return new PrintServiceMac();
        } else if (osName.contains("linux")) {
            return new PrintServiceLinux();
        } else {
            System.err.println("Sistema operativo no soportado: " + osName + ". Usando estrategia por defecto (Linux).");
        }
        
        return null;
	}

}
