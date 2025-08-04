# 🧠 Instalación de Tesseract en Ubuntu (con soporte OCR completo)

Este proyecto utiliza [Tess4J](https://github.com/nguyenq/tess4j) como puente Java hacia la librería nativa Tesseract OCR.

## 🔧 Requisitos

- Ubuntu 22.04 o superior
- Java 17 o superior
- Maven
- Git
- Dependencias nativas (TIFF, Leptonica, Cairo, etc.)

## 📦 Instalación automática

Puedes ejecutar el siguiente script para compilar e instalar **Tesseract 5.3.4** desde código fuente con soporte completo:

```bash
chmod +x instalar_tesseract.sh
./instalar_tesseract.sh
```

Este script:
1. Desactiva un repositorio roto (Kubernetes).
2. Instala todas las dependencias necesarias (incluye soporte para TIFF).
3. Clona `tesseract-ocr` desde GitHub.
4. Compila e instala en `/usr/local/lib`.
5. Verifica que `libtesseract.so` y `pixReadMemTiff` estén disponibles.

## 📂 Datos de idioma

Tesseract necesita archivos `.traineddata` para funcionar. Asegúrate de que estén en:

```
/usr/share/tesseract-ocr/5/tessdata/
```

Puedes instalar español e inglés así:

```bash
sudo apt install tesseract-ocr-spa tesseract-ocr-eng
```

O copiarlos manualmente desde [tessdata GitHub](https://github.com/tesseract-ocr/tessdata).

## 🚀 Ejecución desde Eclipse o Maven

Si usas Eclipse, asegúrate de que la JVM tenga acceso a la librería nativa:

```bash
-Djna.library.path=/usr/local/lib
```

En Maven puedes usar:

```bash
mvn exec:java -Dexec.mainClass="com.alvaro.ocr.OCRTest" \
  -Dexec.jvmArgs="-Djna.library.path=/usr/local/lib"
```

## ⚠️ Notas comunes

- Si ves el warning `Invalid resolution 1 dpi`, puedes ignorarlo.
- Asegúrate de renderizar imágenes a **300 DPI o más** para buenos resultados con OCR.
- Usa `renderImageWithDPI(page, 300)` en PDFBox.
