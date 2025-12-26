package com.itsqmet.controler;


import com.itsqmet.entity.Curso;
import com.itsqmet.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public String listarCursos(
            @RequestParam(required = false, defaultValue = "") String buscarCurso,
            Model model) {

        model.addAttribute("cursos",
                cursoService.buscarCursoPorNombre(buscarCurso));
        model.addAttribute("buscarCurso", buscarCurso);

        return "pages/listaCursos";
    }

    @GetMapping("/form")
    public String formCurso(Model model) {
        model.addAttribute("curso", new Curso());
        return "pages/formCurso";
    }

    @PostMapping("/guardar")
    public String guardarCurso(Curso curso) {
        cursoService.guardarCurso(curso);
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("curso",
                cursoService.buscarCursoById(id).orElse(new Curso()));
        return "pages/formCurso";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        cursoService.eliminarCurso(id);
        return "redirect:/cursos";
    }
}