package com.codegnan.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.codegnan.service.SummaryService;
import com.codegnan.service.TextExtractService;

@RestController
@RequestMapping("/api/summarize")
@CrossOrigin
public class TextController {
	
	private final TextExtractService ts;
	private final SummaryService ss;
	public TextController(TextExtractService ts, SummaryService ss) {
		super();
		this.ts = ts;
		this.ss = ss;
	}
	
	@PostMapping("/text")
	public ResponseEntity<?>summarizeT(@RequestBody String text){
			return ResponseEntity.ok(ss.summarize(text));
}
	@PostMapping("/file")
	public ResponseEntity<?>summarizeFile(@RequestParam("file")MultipartFile file){
		try {
			String text=ts.extractText(file);
			if(text.isBlank()) {
				return ResponseEntity.badRequest().body("File Contains no Text");
				
			}
			String summary=ss.summarize(text);
			return ResponseEntity.ok(summary);
		}catch(Exception e) {
			return ResponseEntity.internalServerError().body("Error: "+e.getMessage());
		}
	}
	
	}
