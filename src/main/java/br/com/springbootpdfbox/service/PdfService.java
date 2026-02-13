package br.com.springbootpdfbox.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.springframework.stereotype.Service;

@Service
public class PdfService {

	public byte[] generateTextPdf(String text) throws IOException {
		try(PDDocument document = new PDDocument()){
			PDPage page = new PDPage();
			
			document.addPage(page);
			
			try(PDPageContentStream content = new PDPageContentStream(document, page)){
				content.beginText();
				
				content.setFont(new PDType1Font(Standard14Fonts.FontName.TIMES_ROMAN), 12);
				
				content.newLineAtOffset(100, 700);
				content.showText(text);
				
				
				
				content.endText();
			}
			
			ByteArrayOutputStream output = new ByteArrayOutputStream();
            document.save(output);
            return output.toByteArray();
			
		}
	}
	
	public byte[] generateTablePdf() throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                // Configurações da tabela
                final int rows = 5;
                final int cols = 3;
                final float rowHeight = 20f;
                final float tableWidth = 500f;
                final float tableHeight = rowHeight * rows;
                final float colWidth = tableWidth / (float) cols;
                final float xStart = 50f;
                final float yStart = 750f; // Topo da página

                // 1. Desenhar as linhas (horizontais)
                for (int i = 0; i <= rows; i++) {
                    contentStream.moveTo(xStart, yStart - (i * rowHeight));
                    contentStream.lineTo(xStart + tableWidth, yStart - (i * rowHeight));
                    contentStream.stroke();
                }

                // 2. Desenhar as colunas (verticais)
                for (int i = 0; i <= cols; i++) {
                    contentStream.moveTo(xStart + (i * colWidth), yStart);
                    contentStream.lineTo(xStart + (i * colWidth), yStart - tableHeight);
                    contentStream.stroke();
                }

                // 3. Adicionar Texto nas Células
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 10);
                
                float textX = xStart + 5;
                float textY = yStart - 15;

                // Exemplo de preenchimento (Cabeçalho)
                String[] headers = {"ID", "Produto", "Preço"};
                for (int i = 0; i < headers.length; i++) {
                    contentStream.beginText();
                    contentStream.newLineAtOffset(textX + (i * colWidth), textY);
                    contentStream.showText(headers[i]);
                    contentStream.endText();
                }
                
                // Exemplo de preenchimento (Dados)
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 10);
                for (int row = 1; row < rows; row++) {
                    textY -= rowHeight;
                    contentStream.beginText();
                    contentStream.newLineAtOffset(textX, textY);
                    contentStream.showText("Item " + row);
                    contentStream.endText();
                    
                    contentStream.beginText();
                    contentStream.newLineAtOffset(textX + colWidth, textY);
                    contentStream.showText("Descrição do produto " + row);
                    contentStream.endText();
                }
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        }
    }
	
	
}
