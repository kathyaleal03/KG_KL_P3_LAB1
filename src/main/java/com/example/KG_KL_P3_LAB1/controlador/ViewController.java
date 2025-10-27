package com.example.KG_KL_P3_LAB1.controlador;



import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/")
    public String mostrarPaginaPrincipal() {
        // Busca el archivo 'index.html' dentro de src/main/resources/templates/
        return "index";
    }
}