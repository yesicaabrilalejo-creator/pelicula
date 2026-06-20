package com.peliculas.service;

import com.peliculas.entity.Pelicula;
import com.peliculas.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaService {

    @Autowired
    private PeliculaRepository peliculaRepository;

    public List<Pelicula> listarPeliculas() {
        return peliculaRepository.findAll();
    }

    public Pelicula guardarPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    public Pelicula obtenerPorId(Long id) {
        return peliculaRepository.findById(id).orElse(null);
    }

    public Pelicula actualizarPelicula(Long id, Pelicula pelicula) {
        Pelicula existente = peliculaRepository.findById(id).orElse(null);

        if (existente != null) {
            existente.setTitulo(pelicula.getTitulo());
            existente.setDirector(pelicula.getDirector());
            existente.setAnioLanzamiento(pelicula.getAnioLanzamiento());
            existente.setGenero(pelicula.getGenero());
            existente.setSinopsis(pelicula.getSinopsis());

            return peliculaRepository.save(existente);
        }

        return null;
    }

    public void eliminarPelicula(Long id) {
        peliculaRepository.deleteById(id);
    }
}
