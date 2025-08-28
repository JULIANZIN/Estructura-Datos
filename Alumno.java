import java.util.Vector;

public class Alumno {
    private String nombre;
    private String identificacion;
    private double nota1;
    private double nota2;
    private double nota3;

    // Constructor
    public Alumno(String nombre, String identificacion, double nota1, double nota2, double nota3) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    // Método para calcular el promedio ponderado
    public double calcularPromedio() {
        return (this.nota1 * 0.30) + (this.nota2 * 0.30) + (this.nota3 * 0.40);
    }

    // Getters para acceder a las propiedades
    public String getNombre() {
        return nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public double getNotaFinal() {
        return calcularPromedio();
    }

    // Método principal (main)
    public static void main(String[] args) {
        // Crear un vector de tipo Alumno usando la clase Vector
        Vector<Alumno> vectorAlumnos = new Vector<>();

        // Agregar alumnos al vector
        vectorAlumnos.add(new Alumno("Julian Alejandro", "12345", 4.0, 3.5, 4.5));
        vectorAlumnos.add(new Alumno("Isa molano", "34565", 2.5, 3.0, 2.0));
        vectorAlumnos.add(new Alumno("Maria Camila", "34567", 5.0, 4.8, 4.9));

        // Recorrer el vector y mostrar la información de cada alumno
        for (Alumno alumno : vectorAlumnos) {
            double notaFinal = alumno.getNotaFinal();
            String estado = (notaFinal >= 3.0) ? "Aprobó" : "No Aprobó";

            System.out.println("Nombre: " + alumno.getNombre());
            System.out.println("Identificación: " + alumno.getIdentificacion());
            System.out.printf("Nota final: %.2f%n", notaFinal);
            System.out.println("Estado: " + estado);
            System.out.println("--------------------");
        }
    }
}