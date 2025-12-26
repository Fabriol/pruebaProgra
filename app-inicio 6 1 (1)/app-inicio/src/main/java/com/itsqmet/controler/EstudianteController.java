package com.itsqmet.controler;


import com.itsqmet.service.CursoService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;



@Controller
@RequestMapping("/estudiante")
public class EstudianteController {

    @Autowired
    private CursoService cursoService;

    @GetMapping("/dashboard")
    public String dashboard() {
        return "pages/panelEstudiante";
    }

    @GetMapping("/cursos")
    public String verCursos(Model model) {
        model.addAttribute("cursos", cursoService.mostrarCursos());
        return "pages/cursosEstudiante";
    }
}