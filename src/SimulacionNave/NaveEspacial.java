package SimulacionNave;

public class NaveEspacial {

    private final String nombre;
    private int combustible;
    private final int capacidadMax;
    private final int consumoPorKm;

    public NaveEspacial(String nombre, int combustibleInicial, int capacidadMax, int consumoPorKm) {
        this.nombre = nombre;
        this.capacidadMax = Math.max(1, capacidadMax);
        this.consumoPorKm = Math.max(1, consumoPorKm);
        this.combustible = Math.min(Math.max(0, combustibleInicial), this.capacidadMax);
    }

    public void despegar() {
        System.out.println("La nave " + nombre + " está despegando...");
    }

    public void avanzar(int distanciaKm) {
        if (distanciaKm <= 0) {
            System.out.println("La distancia debe ser positiva.");
            return;
        }
        int requerido = distanciaKm * consumoPorKm;
        if (requerido > combustible) {
            System.out.println("Combustible insuficiente para avanzar " + distanciaKm + " km.");
            return;
        }
        combustible -= requerido;
        System.out.println("La nave avanzó " + distanciaKm + " km. Combustible restante: " + combustible);
    }

    public void recargarCombustible(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad inválida para recargar.");
            return;
        }
        int nuevoNivel = combustible + cantidad;
        if (nuevoNivel > capacidadMax) {
            combustible = capacidadMax;
            System.out.println("Recarga limitada por capacidad máxima. Combustible: " + combustible);
        } else {
            combustible = nuevoNivel;
            System.out.println("Recarga exitosa. Combustible: " + combustible);
        }
    }

    public void mostrarEstado() {
        System.out.println("Nave " + nombre + " | Combustible: " + combustible + "/" + capacidadMax);
    }
}
