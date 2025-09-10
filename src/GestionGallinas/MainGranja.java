package GestionGallinas;

public class MainGranja {

    public static void main(String[] args) {
        Gallina g1 = new Gallina(1, 10);
        Gallina g2 = new Gallina(2, 8);

        g1.envejecer();
        g1.ponerHuevo();
        g1.ponerHuevo();

        g2.envejecer();
        g2.envejecer();
        g2.ponerHuevo();

        g1.mostrarEstado();
        g2.mostrarEstado();
    }
}
