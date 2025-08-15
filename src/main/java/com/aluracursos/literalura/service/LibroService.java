package com.aluracursos.literalura.service;

import com.aluracursos.literalura.model.Autor;
import com.aluracursos.literalura.model.Libro;
import com.aluracursos.literalura.repository.AutorRepository;
import com.aluracursos.literalura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    public void registrarLibro(Scanner scanner) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String nombreAutor = scanner.nextLine();
        System.out.print("Idioma: ");
        String idioma = scanner.nextLine();

        int anio = 0;
        System.out.print("Año de publicación: ");

        try {
            String anioString = scanner.nextLine();
            if (!anioString.isBlank()) {
                anio = Integer.parseInt(anioString);
            } else {
                System.out.println("❌ No se ingresó un año. Se guardará 0 como valor por defecto.");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: El año de publicación debe ser un número entero. Se guardará 0 como valor por defecto.");
        }

        Autor autor = new Autor();
        autor.setNombre(nombreAutor);
        autorRepository.save(autor);

        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setIdioma(idioma);
        libro.setAnioPublicacion(anio);
        libroRepository.save(libro);

        System.out.println("✅ Libro registrado con éxito.");
    }

    public void buscarLibroPorTitulo(Scanner scanner) {
        System.out.print("Ingrese el título: ");
        String titulo = scanner.nextLine();
        libroRepository.findByTituloContainingIgnoreCase(titulo)
                .forEach(System.out::println);
    }

    public void listarLibros() {
        libroRepository.findAll().forEach(System.out::println);
    }

    public void listarAutores() {
        autorRepository.findAll().forEach(System.out::println);
    }

    public void listarLibrosPorIdioma(Scanner scanner) {
        System.out.print("Ingrese el idioma: ");
        String idioma = scanner.nextLine();
        libroRepository.findByIdiomaIgnoreCase(idioma)
                .forEach(System.out::println);
    }

    public void listarAutoresVivosPorAnio(Scanner scanner) {
        System.out.print("Ingrese el año: ");
        int anio = 0;
        try {
            String anioString = scanner.nextLine();
            anio = Integer.parseInt(anioString);
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Por favor, ingrese un año válido (un número entero).");
            return;
        }
//
        List<Autor> autores = autorRepository.findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqualOrAnioFallecimientoIsNull(anio, anio);

        if (autores.isEmpty()) {
            System.out.println("❌ No se encontraron autores vivos en ese año.");
        } else {
            System.out.println("📜 Autores vivos en " + anio + ":");
            autores.forEach(System.out::println);
        }
    }
}
