package br.com.kaiomuniz.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Service
public class GeminiAIService {

	private final Client client;

	public static final String regra =

			"""
					Você é um chef de cozinha criativo.
					Com base apenas nos ingredientes que eu passar,
					crie uma receita com: nome do prato,
					modo de preparo detalhado,
					sugestões de variação/acompanhar
					e uma dica final do chef, maximo 500 caracteres.
					   """;

	public GeminiAIService(@Value("${apikey}") String apiKey) {
		this.client = Client.builder().apiKey(apiKey).build();
	}

	public String gerarReceita(String ingredientes) {

		try {

			GenerateContentResponse response = client.models.generateContent("gemini-2.5-flash",
					regra + "\n\n" + ingredientes, null);

			return response.text();

		} catch (Exception e) {
			e.printStackTrace();
			return "Erro ao gerar receita: " + e.getMessage();
		}
	}

}