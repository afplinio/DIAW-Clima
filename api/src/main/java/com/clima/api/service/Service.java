package com.clima.api.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class Service {
      private static final String BASE_URL = "https://api.open-meteo.com/v1/forecast?latitude=-19.9208&longitude=-43.9378&daily=temperature_2m_max,temperature_2m_min&hourly=temperature_2m&current=temperature_2m,relative_humidity_2m,wind_speed_10m,wind_direction_10m,precipitation,rain,showers,snowfall&forecast_days=1";

    private String consultarURL(String apiUrl){
        String dados = "";
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(apiUrl, String.class);
        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            dados = responseEntity.getBody();
        } else {
            dados = "Falha ao obter dados. Código de status: " + responseEntity.getStatusCode();
        }
        return dados;
    }

    public String consultar() {
        return consultarURL(BASE_URL);
    }

  public String consultarTemperaturaAtual() {
        String dados = consultarURL(BASE_URL);

        int current = dados.indexOf("\"current\":");

        int inicio = dados.indexOf("\"temperature_2m\":", current) + 17;
        int fim = dados.indexOf(",", inicio);

        return dados.substring(inicio, fim);
    }

    public String consultarUmidadeDoAr() {
        String dados = consultarURL(BASE_URL);

        int current = dados.indexOf("\"current\":");

        int inicio = dados.indexOf("\"relative_humidity_2m\":", current) + 23;
        int fim = dados.indexOf(",", inicio);

        return dados.substring(inicio, fim);
    }

    public String consultarVelocidadeDoTempo() {
        String dados = consultarURL(BASE_URL);

        int current = dados.indexOf("\"current\":");

        int inicio = dados.indexOf("\"wind_speed_10m\":", current) + 18;
        int fim = dados.indexOf(",", inicio);

        return dados.substring(inicio, fim);
    }

    public String consultarCondicaoClimatica() {
        String dados = consultarURL(BASE_URL);

        int current = dados.indexOf("\"current\":");

        int inicio = dados.indexOf("\"rain\":", current) + 7;
        int fim = dados.indexOf(",", inicio);

        return dados.substring(inicio, fim);
    }

    public String consultarTemperaturaMaxima() {
        String dados = consultarURL(BASE_URL);

        int inicio = dados.indexOf("\"temperature_2m_max\":[") + 22;
        int fim = dados.indexOf("]", inicio);

        return dados.substring(inicio, fim);
    }

    public String consultarTemperaturaMinima() {
        String dados = consultarURL(BASE_URL);

        int inicio = dados.indexOf("\"temperature_2m_min\":[") + 22;
        int fim = dados.indexOf("]", inicio);

        return dados.substring(inicio, fim);
    }

    public String consultarDescricaoDoTempo() {
        String dados = consultarURL(BASE_URL);

        int current = dados.indexOf("\"current\":");

        int inicio = dados.indexOf("\"wind_direction_10m\":", current) + 22;
        int fim = dados.indexOf(",", inicio);

        return dados.substring(inicio, fim);
    }
}
