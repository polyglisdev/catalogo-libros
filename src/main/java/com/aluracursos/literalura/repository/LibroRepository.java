//package com.aluracursos.literalura.repository;
//
//import com.aluracursos.literalura.model.Libro;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//import java.util.Optional;
//
//@Repository
//public interface LibroRepository extends JpaRepository<Libro, Long> {
//
//    Optional<Libro> findByTituloIgnoreCase(String titulo);

//}
//
//package com.aluracursos.literalura.repository;
//
//import com.aluracursos.literalura.model.Autor;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface AutorRepository extends JpaRepository<Autor, Long> {
//    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqualOrAnioFallecimientoIsNull(Integer anioNacimiento, Integer anioFallecimiento);
//    Optional<Autor> findByNombre(String nombre);
//}

package com.aluracursos.literalura.repository;

import com.aluracursos.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    List<Libro> findByIdiomaIgnoreCase(String idioma);
}