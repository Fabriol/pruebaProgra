package com.itsqmet.service;

import com.itsqmet.entity.Curso;
import com.itsqmet.repostitory.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;


@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    // LISTAR cursos (ADMIN / DOCENTE / ESTUDIANTE)
    public List<Curso> mostrarCursos() {
        return cursoRepository.findAll();
    }

    // BUSCAR por ID
    public Optional<Curso> buscarCursoById(Long id) {
        return cursoRepository.findById(id);
    }

    // BUSCAR por nombre (buscador)
    public List<Curso> buscarCursoPorNombre(String buscarCurso) {
        if (buscarCurso == null || buscarCurso.isEmpty()) {
            return cursoRepository.findAll();
        }
        return cursoRepository.findByNombreContainingIgnoreCase(buscarCurso);
    }

    // GUARDAR curso
    public Curso guardarCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    // ACTUALIZAR curso
    public Curso actualizarCurso(Long id, Curso curso) {
        Curso cursoExistente = buscarCursoById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Curso no existe"));

        cursoExistente.setNombre(curso.getNombre());
        cursoExistente.setCupo(curso.getCupo());

        return cursoRepository.save(cursoExistente);
    }

    // ELIMINAR curso
    public void eliminarCurso(Long id) {
        Curso curso = buscarCursoById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Curso no existe"));
        cursoRepository.delete(curso);
    }
}