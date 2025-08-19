package com.aluracursos.literalura;

import com.aluracursos.literalura.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.InputMismatchException;
import java.util.Scanner;

@SpringBootApplication
public class CatalogoApplication implements CommandLineRunner {

    @Autowired
    private LibroService libroService;

    public static void main(String[] args) {
        SpringApplication.run(CatalogoApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n📚 Catálogo LiterAlura 📚");
            System.out.println("1 - Registrar libro");
            System.out.println("2 - Buscar libro por título");
            System.out.println("3 - Listar libros registrados");
            System.out.println("4 - Listar autores registrados");
            System.out.println("5 - Listar libros por idioma");
            System.out.println("6 - Listar autores vivos en un determinado año");
            System.out.println("0 - Salir");
            System.out.print("Seleccione una opción: ");
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer
            } catch (InputMismatchException e) {
                System.out.println("❌ Opción inválida. Por favor, ingrese un número.");
                scanner.nextLine(); // limpiar buffer en caso de error
                opcion = -1; // para que el bucle continúe a pesar del error
            }

            switch (opcion) {
                case 1 -> libroService.registrarLibro(scanner);
                case 2 -> libroService.buscarLibroPorTitulo(scanner);
                case 3 -> libroService.listarLibros();
                case 4 -> libroService.listarAutores();
                case 5 -> libroService.listarLibrosPorIdioma(scanner);
                case 6 -> libroService.listarAutoresVivosPorAnio(scanner);
                case 0 -> System.out.println("¡Hasta pronto, que tengas una agradable lectura");
                default -> {
                    if (opcion != -1) {
                        System.out.println("❌ Opción inválida. Intente de nuevo.");
                    }
                }
            }
        } while (opcion != 0);
    }
}