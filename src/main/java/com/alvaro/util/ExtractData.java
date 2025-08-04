package com.alvaro.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.alvaro.domain.DTE;

public class ExtractData {
	
	public static DTE convertStringToDTE(String text) {
		DTE dte = new DTE();
		
	// INI: Numero de Factura
        Pattern numPattern = Pattern.compile("ELECTRONICA\\s*Nº(\\d+)");
        Matcher numMatcher = numPattern.matcher(text);        
        
        if (numMatcher.find()) {
        	System.out.println("Encontrado.");
            dte.setNum(Long.parseLong(numMatcher.group(1)));
        }else {
        	System.out.println("NO ENCONTRADO");
        	numPattern = Pattern.compile("N\\*\\s*(\\d+)");
            numMatcher = numPattern.matcher(text);
            if (numMatcher.find()) {
                dte.setNum(Long.parseLong(numMatcher.group(1)));
            }
        }
    // FIN: Numero de Factura
        

        // RUT y DV del Cliente
        Pattern rutDvPattern = Pattern.compile("R.U.T\\.:\\s*(\\d{2}\\.\\d{3}\\.\\d{3})\\-\\s*([0-9Kk])");
        Matcher rutDvMatcher = rutDvPattern.matcher(text);
        
        if (rutDvMatcher.find()) {
            String rutStr = rutDvMatcher.group(1).replace(".", ""); // Eliminar puntos
            dte.setRut(Integer.parseInt(rutStr));
            dte.setDv(rutDvMatcher.group(2).toUpperCase()); // Asegurarse que el DV sea mayúscula
        }else {
        	rutDvPattern = Pattern.compile("RUT\\s*:\\s*(\\d{2}\\.?\\d{3}\\.?\\d{3})\\-\\s*([0-9Kk])");
            rutDvMatcher = rutDvPattern.matcher(text);
            
            int startIndex = text.indexOf("RUT"); // Busca a partir de aquí
            if (startIndex != -1) {
                rutDvMatcher = rutDvPattern.matcher(text.substring(startIndex));
                if (rutDvMatcher.find()) {
                    String rutStr = rutDvMatcher.group(1).replace(".", ""); // Eliminar puntos
                    dte.setRut(Integer.parseInt(rutStr));
                    dte.setDv(rutDvMatcher.group(2).toUpperCase()); // Asegurarse que el DV sea mayúscula
                } else {
                    rutDvMatcher = rutDvPattern.matcher(text);
                    if (rutDvMatcher.find()) {
                        String rutStr = rutDvMatcher.group(1).replace(".", "");
                        dte.setRut(Integer.parseInt(rutStr));
                        dte.setDv(rutDvMatcher.group(2).toUpperCase());
                    }
                }
            }
        }
        
        
        // Nombre del Cliente
        Pattern nomPattern = Pattern.compile("SEÑOR\\(ES\\):\\s*([A-Z0-9\\s]+)");
        Matcher nomMatcher = nomPattern.matcher(text);
        if (nomMatcher.find()) {
            dte.setNom(nomMatcher.group(1).trim());
        }else {
        	nomPattern = Pattern.compile("SEÑOR \\(ES\\) :\\s*([A-Za-záéíóúüñÁÉÍÓÚÜÑ\\s]+)");
            nomMatcher = nomPattern.matcher(text);
            if (nomMatcher.find()) {
                dte.setNom(nomMatcher.group(1).trim());
            }
        }

        // 4. Fecha Emisión
        Pattern fechaPattern = Pattern.compile("Fecha Emision:\\s*(\\d{1,2}\\s*de\\s*[A-Za-záéíóúüñÁÉÍÓÚÜÑ]+\\s*del\\s*\\d{4})");
        Matcher fechaMatcher = fechaPattern.matcher(text);
        if (fechaMatcher.find()) {
            String fechaStr = fechaMatcher.group(1);
            // Formato de fecha del texto: "25 de Junio del 2025"
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd 'de' MMMM 'del' yyyy");
            try {
                dte.setFechaEmision(dateFormat.parse(fechaStr));
            } catch (ParseException e) {
                System.err.println("Error al parsear la fecha: " + fechaStr + " - " + e.getMessage());
            }
        }

        // 5. Monto Total
        Pattern montoPattern = Pattern.compile("TOTAL\\s*\\$\\s*([0-9\\.]+)");
        Matcher montoMatcher = montoPattern.matcher(text);
        if (montoMatcher.find()) {
            String montoStr = montoMatcher.group(1).replace(".", ""); // Eliminar puntos para parsear como Double
            dte.setMonto(Double.parseDouble(montoStr));
        }

        return dte;
		
	}
}
