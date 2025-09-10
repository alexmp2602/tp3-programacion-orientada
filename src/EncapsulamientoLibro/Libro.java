package EncapsulamientoLibro;

public class Libro {

    private final String titulo;
    private final String autor;
    private int anioPublicacion;

    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        if (anioPublicacion < 1450 || anioPublicacion > 2100) {
            System.out.println("Año inválido: " + anioPublicacion + ". No se actualiza.");
            this.anioPublicacion = 1450;
        } else {
            this.anioPublicacion = anioPublicacion;
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        if (anioPublicacion < 1450 || anioPublicacion > 2100) {
            System.out.println("Año inválido: " + anioPublicacion + ". No se actualiza.");
            return;
        }
        this.anioPublicacion = anioPublicacion;
    }
}
