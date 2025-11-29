package br.com.atividade04.controller;

import br.com.atividade04.model.Cotacao;
import br.com.atividade04.model.Moeda;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class CotacaoController {

    private static final String BASE_URL = "https://economia.awesomeapi.com.br/json/last/";

    private final HttpClient httpClient;
    private final Gson gson;

    public CotacaoController() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public Cotacao buscarCotacao(String codigoMoeda) throws IOException, InterruptedException {
        String codigoNormalizado = codigoMoeda.trim().toUpperCase();
        String par = codigoNormalizado + "-BRL";

        String url = BASE_URL + par;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Erro na requisição HTTP. Código: " + response.statusCode());
        }

        String body = response.body();

        JsonObject root = JsonParser.parseString(body).getAsJsonObject();
        if (root.entrySet().isEmpty()) {
            throw new IOException("Resposta da API vazia ou inválida para a moeda: " + codigoNormalizado);
        }

        Map.Entry<String, JsonElement> entry = root.entrySet().iterator().next();
        JsonObject objCotacao = entry.getValue().getAsJsonObject();

        Cotacao cotacao = gson.fromJson(objCotacao, Cotacao.class);

        Moeda moeda = new Moeda(cotacao.getCode(), cotacao.getCodein(), cotacao.getName());
        cotacao.setMoeda(moeda);

        return cotacao;
    }
}
