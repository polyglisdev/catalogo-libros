package com.aluracursos.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    private Integer anioPublicacion;
    private String idioma;

    public Libro() {}

    public Libro(String titulo, Autor autor, Integer anioPublicacion, String idioma) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.idioma = idioma;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(Integer anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        String autorNombre = (autor != null) ? autor.getNombre() : "Desconocido";
        String anio = (anioPublicacion != null) ? anioPublicacion.toString() : "N/A";
        String idiomaStr = (idioma != null) ? idioma : "N/A";

        return String.format(
                "📖 Título: %s | Autor: %s | Año: %s | Idioma: %s",
                titulo != null ? titulo : "Desconocido",
                autorNombre,
                anio,
                idiomaStr
        );
    }
}