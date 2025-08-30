package br.com.kaiomuniz.domain.entities;

import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "produtos")
public class Produto {
	
	@Id
	private UUID id;
	
	private String nome;
	private String quantidade;
	
	public Produto() {
		this.id = UUID.randomUUID();
	}

}