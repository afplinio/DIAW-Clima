package com.clima.api.controller;

import com.clima.api.service.Service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    Service service = new Service();

    @GetMapping("/consultar")
    public String consultar(){
        return service.consultar();
    }   
      
    @GetMapping("/consultar/temperatura")
    public String consultarTemperaturaAtual(){
        return service.consultarTemperaturaAtual();
    }    
        
    @GetMapping("/consultar/umidade")
    public String consultarUmidadeDoAr(){
        return service.consultarUmidadeDoAr();
    }      
    
    @GetMapping("/consultar/velocidadeTempo")
    public String consultarVelocidadeDoTempo(){
        return service.consultarVelocidadeDoTempo();
    }      
    
    @GetMapping("/consultar/condicaoClimatica")
    public String consultarCondicaoClimatica(){
        return service.consultarCondicaoClimatica();
    }      
    
    @GetMapping("/consultar/temperatuaMaxima")
    public String consultarTemperaturaMaxima(){
        return service.consultarTemperaturaMaxima();
    }  

    @GetMapping("/consultar/temperaturaMinima")
    public String consultarTemperaturaMinima(){
        return service.consultarTemperaturaMinima();
    } 
}
