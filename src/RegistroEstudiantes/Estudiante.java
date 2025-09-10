package RegistroEstudiantes;

public class Estudiante {
    private final String nombre;
    private final String apellido;
    private String curso;
    private double calificacion; // 0.0 a 10.0

    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = normalizarCalificacion(calificacion);
    }

    private static double normalizarCalificacion(double v) {
        if (v < 0) return 0;
        if (v > 10) return 10;
        return v;
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCurso() { return curso; }
    public double getCalificacion() { return calificacion; }

    public void setCurso(String curso) { this.curso = curso; }
    public void setCalificacion(double calificacion) {
        this.calificacion = normalizarCalificacion(calificacion);
    }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " " + apellido +
                " | Curso: " + curso + " | Calificación: " + calificacion);
    }

    public void subirCalificacion(double puntos) { setCalificacion(this.calificacion + puntos); }
    public void bajarCalificacion(double puntos) { setCalificacion(this.calificacion - puntos); }
}
