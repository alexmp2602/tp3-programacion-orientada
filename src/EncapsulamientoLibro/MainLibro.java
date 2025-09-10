package EncapsulamientoLibro;

public class MainLibro {

    public static void main(String[] args) {
        Libro l = new Libro("El juego de Ender", "Orson Scott Card", 1985);
        System.out.println(l.getTitulo() + " - " + l.getAutor() + " (" + l.getAnioPublicacion() + ")");

        l.setAnioPublicacion(1200); // inválido
        System.out.println("Año tras intento inválido: " + l.getAnioPublicacion());

        l.setAnioPublicacion(2000); // válido
        System.out.println("Año final: " + l.getAnioPublicacion());
    }
}
