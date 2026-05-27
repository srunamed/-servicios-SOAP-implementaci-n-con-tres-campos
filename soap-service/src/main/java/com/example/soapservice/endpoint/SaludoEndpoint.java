package com.example.soapservice.endpoint;

import com.example.soapservice.service.SaludoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;

@Endpoint
public class SaludoEndpoint {

    private static final String NAMESPACE = "http://example.com/saludo";

    @Autowired
    private SaludoService saludoService;

    @PayloadRoot(namespace = NAMESPACE, localPart = "getSaludoRequest")
    @ResponsePayload
    public Element getSaludo(@RequestPayload Element request) throws Exception {
        String nombre = request.getElementsByTagNameNS(NAMESPACE, "nombre")
                               .item(0).getTextContent();
        int edad = Integer.parseInt(
                       request.getElementsByTagNameNS(NAMESPACE, "edad")
                              .item(0).getTextContent());

        String mensaje = saludoService.generarSaludo(nombre, edad);

        Document doc = DocumentBuilderFactory.newInstance()
                           .newDocumentBuilder().newDocument();
        Element response = doc.createElementNS(NAMESPACE, "getSaludoResponse");
        Element mensajeEl = doc.createElementNS(NAMESPACE, "mensaje");
        mensajeEl.setTextContent(mensaje);
        response.appendChild(mensajeEl);

        return response;
    }
}
