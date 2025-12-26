package com.itsqmet.controler;

import com.itsqmet.entity.Libro;
import com.itsqmet.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;
    //LEER
    @GetMapping
    public String listaLibros(@RequestParam(name = "buscarLibro",
    required= false, defaultValue="") String buscarLibro,Model model){
        List<Libro> libros= libroService.buscarLibroPorTitulo(buscarLibro);
        model.addAttribute("buscarLibro", buscarLibro);
        model.addAttribute("libros",libros);
        return "pages/libroLista";
    }
    //GUARDAR
    @GetMapping("/formLibro")
    public String formularioLibro(Model model){
        Libro libro = new Libro();

        model.addAttribute("libro" , libro);
        return "pages/libroForm";

    }
    //enviar datos

    @PostMapping("/registrarLibro") //
    public String guardarLibro(@Valid @ModelAttribute Libro libro){
        libroService.guardarLibro(libro);
        return "redirect:/libros"; // redirige a la lista
    }

//actualizar

    @GetMapping("/editarLibro/{id}")
    public String actualizarLibro(@PathVariable Long id, Model model){
        Optional<Libro> libro = libroService.buscarLibroByid(id);
        model.addAttribute("libro", libro);
        return "pages/libroForm";

    }
    //eliminar
    @DeleteMapping("/eliminarLibro/{id}")
    public String eliminarLibro(@PathVariable Long id){
        libroService.eliminarLibro(id);
        return "redirect:/libros";

    }
}
