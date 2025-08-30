package br.com.kaiomuniz.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.kaiomuniz.services.GeminiAIService;

@RestController
@RequestMapping("/gemini")
public class GeminiAIController {
	
	@Autowired GeminiAIService geminiAIService;
	
	@PostMapping
	public ResponseEntity<String> gerarReceita(@RequestBody String ingredientes) {

		return ResponseEntity.ok(geminiAIService.gerarReceita(ingredientes));

	}

}
