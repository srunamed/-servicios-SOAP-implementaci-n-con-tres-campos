package com.example.soapservice.service;

import org.springframework.stereotype.Service;

@Service
public class SaludoService {

    public String generarSaludo(String nombre, int edad) {
        return "Hola " + nombre + ", tienes " + edad + " años. ¡Bienvenido al servicio SOAP!";
    }
}
