package RegistroEstudiantes;

public class MainEstudiante {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Alex", "Pereyra", "Programación II", 7.5);
        e.mostrarInfo();
        e.subirCalificacion(1.0);
        e.mostrarInfo();
        e.bajarCalificacion(3.0);
        e.mostrarInfo();
    }
}
