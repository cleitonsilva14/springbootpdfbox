package br.com.springbootpdfbox.controller;

import java.io.IOException;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.springbootpdfbox.service.PdfService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/pdf")
public class PDFController {

	
	private final PdfService pdfService;
	
	@GetMapping
	public ResponseEntity<String> index(){
		return ResponseEntity
				.status(HttpStatus.OK)
				.body("Hello World");
	}
	
	@GetMapping("/generate")
	public ResponseEntity<byte[]> generatePDF(@RequestParam(defaultValue = "No value ") String text ) throws IOException{
		
		
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=%s.pdf".formatted(UUID.randomUUID()))
				.contentType(MediaType.APPLICATION_PDF)
				.body(pdfService.generateTextPdf(text));
	}
	
	@GetMapping("/generate/table")
	public ResponseEntity<byte[]> generateTablePdf() throws IOException{
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=%s.pdf".formatted(UUID.randomUUID()))
				.contentType(MediaType.APPLICATION_PDF)
				.body(pdfService.generateTablePdf());
	}

	
}
