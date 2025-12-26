package com.itsqmet.controler;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/docente")
public class DocenteController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "pages/panelDocente";
    }
}