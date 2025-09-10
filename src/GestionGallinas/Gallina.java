package GestionGallinas;

public class Gallina {

    private final int idGallina;
    private int edad; // en semanas
    private int huevosPuestos;

    public Gallina(int idGallina, int edadInicial) {
        this.idGallina = idGallina;
        this.edad = Math.max(0, edadInicial);
        this.huevosPuestos = 0;
    }

    public void envejecer() {
        this.edad++;
    }

    public void ponerHuevo() {
        this.huevosPuestos++;
    }

    public void mostrarEstado() {
        System.out.println("Gallina #" + idGallina + " | Edad: " + edad
                + " semanas | Huevos: " + huevosPuestos);
    }
}
