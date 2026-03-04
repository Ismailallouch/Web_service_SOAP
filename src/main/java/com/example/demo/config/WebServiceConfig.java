package com.example.demo.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs       // Active Spring Web Services
@Configuration  // Classe de configuration Spring
public class WebServiceConfig {

    //  Enregistre le servlet SOAP sur l'URL /ws/*
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext context) {

        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    //  Génère le WSDL automatiquement depuis le XSD
    @Bean(name = "etudiants")  // Le WSDL sera accessible sur /ws/etudiants.wsdl
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema etudiantSchema) {
        DefaultWsdl11Definition definition = new DefaultWsdl11Definition();
        definition.setPortTypeName("EtudiantPort");
        definition.setLocationUri("/ws");
        definition.setTargetNamespace("http://example.com/etudiant");
        definition.setSchema(etudiantSchema);
        return definition;
    }

    //  Charge le fichier XSD
    @Bean
    public XsdSchema etudiantSchema() {
        return new SimpleXsdSchema(new ClassPathResource("etudiant.xsd"));
    }
}