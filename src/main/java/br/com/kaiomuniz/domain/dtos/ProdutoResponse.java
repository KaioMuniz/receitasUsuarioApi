package br.com.kaiomuniz.domain.dtos;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProdutoResponse {
	
	private UUID id;
	private String nome;
	private String quantidade;


}
