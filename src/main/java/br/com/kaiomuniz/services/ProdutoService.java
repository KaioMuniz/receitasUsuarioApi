package br.com.kaiomuniz.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.kaiomuniz.domain.dtos.ProdutoRequest;
import br.com.kaiomuniz.domain.dtos.ProdutoResponse;
import br.com.kaiomuniz.domain.entities.Produto;
import br.com.kaiomuniz.repositories.ProdutoRepository;


@Service
public class ProdutoService {

	@Autowired
	ProdutoRepository produtoRepository;

	public ProdutoResponse post(ProdutoRequest produtoRequest) {

		var produto = new Produto();

		produto.setNome(produtoRequest.getNome());
		produto.setQuantidade(produtoRequest.getQuantidade());
		produtoRepository.save(produto);

		ProdutoResponse produtoResponse = new ProdutoResponse();

		produtoResponse.setId(produto.getId());
		produtoResponse.setNome(produto.getNome());
		produtoResponse.setQuantidade(produto.getQuantidade());

		return produtoResponse;

	}

	public List<Produto> findAll() {
		return produtoRepository.findAll();

	}

}
