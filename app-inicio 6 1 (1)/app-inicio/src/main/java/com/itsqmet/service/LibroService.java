package com.itsqmet.service;

import com.itsqmet.entity.Libro;
import com.itsqmet.repostitory.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;


//inyeccion de instacias
@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;
    //Leer
    public List<Libro> mostrarLibro(){
        return  libroRepository.findAll();
    }
    //buscar por id
    public Optional<Libro> buscarLibroByid(Long id){
        return libroRepository.findById(id);
    }
    //buscar po titulo
    public List<Libro> buscarLibroPorTitulo(String buscarLibro){
        if (buscarLibro==null || buscarLibro.isEmpty()){
            return  libroRepository.findAll();

        }else {
            return libroRepository.findByTituloContainingIgnoreCase(buscarLibro);
        }
    }

    //guardar libro
    public Libro guardarLibro(Libro libro){
        libroRepository.save(libro);
        return libro;
    }
    //ACTUALIZAR PRODUCTO
    public Libro actualizarProducto(Long id, Libro libro) {
        Libro libroExistente = buscarLibroByid(id)
                .orElseThrow(() -> new RuntimeException("Libro no existe"));
        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setISBN(libro.getISBN());
        libroExistente.setDescripcion(libro.getDescripcion());
        libroExistente.setStock(libro.getStock());
        return libroRepository.save(libroExistente);
    }

    //ELIMINAR
    public void eliminarLibro(Long id) {
        Libro libro = buscarLibroByid(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Libro no existe"
                ));
        libroRepository.delete(libro);
    }


}
