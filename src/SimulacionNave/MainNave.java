package SimulacionNave;

public class MainNave {

    public static void main(String[] args) {
        NaveEspacial nave = new NaveEspacial("IABOT-X", 50, 100, 2);
        nave.mostrarEstado();
        nave.despegar();

        nave.avanzar(30);     // debería avisar combustible insuficiente
        nave.recargarCombustible(40);
        nave.avanzar(20);

        nave.mostrarEstado();
    }
}
