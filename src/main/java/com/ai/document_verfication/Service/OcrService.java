package com.ai.document_verfication.Service;





import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

@Service
public class OcrService {

    public String extractText(String filePath) {

        File file = new File(filePath);

        String extension = "";

        int dotIndex = file.getName().lastIndexOf(".");

        if (dotIndex >= 0) {
            extension = file.getName()
                    .substring(dotIndex + 1)
                    .toLowerCase();
        }

        Tesseract tesseract = new Tesseract();

        tesseract.setDatapath(
                "C:/Program Files/Tesseract-OCR/tessdata"
        );

        tesseract.setLanguage("eng");

        try {

            if (extension.equals("pdf")) {

                StringBuilder extractedText = new StringBuilder();

                try (PDDocument document = Loader.loadPDF(file)) {

                    PDFRenderer renderer = new PDFRenderer(document);

                    for (int i = 0; i < document.getNumberOfPages(); i++) {

                        BufferedImage image = renderer.renderImageWithDPI(i, 200);

                        String pageText = tesseract.doOCR(image);

                        extractedText.append(pageText).append("\n");
                    }
                }

                return extractedText.toString();
            }

            if (extension.equals("jpg")
                    || extension.equals("jpeg")
                    || extension.equals("png")) {

                BufferedImage image = ImageIO.read(file);

                if (image == null) {
                    throw new RuntimeException("Unable to read image");
                }

                return tesseract.doOCR(image);
            }

            throw new IllegalArgumentException(
                    "Unsupported document format"
            );

        } catch (TesseractException | IOException e) {

            throw new RuntimeException(
                    "OCR extraction failed: " + e.getMessage()
            );
        }
    }
}



