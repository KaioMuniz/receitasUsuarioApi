package br.com.kaiomuniz.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.kaiomuniz.domain.dtos.ProdutoRequest;
import br.com.kaiomuniz.domain.dtos.ProdutoResponse;
import br.com.kaiomuniz.services.ProdutoService;


@RestController
@RequestMapping("/produtos")
public class ProdutoController {
	
	
	@Autowired ProdutoService produtoService;
	
	@PostMapping
	public ResponseEntity<ProdutoResponse> Post(@RequestBody ProdutoRequest produtoRequest) {
		
		

		return ResponseEntity.ok(produtoService.post(produtoRequest));
	}

	
	
	
	
	
	
	
	
	
	
}