package modelo;

public class cliente {

    private String nombre;
    private String fechaNacimiento;
    private String profesion;
    private double salario1;
    private double salario2;
    private double salario3;

    public cliente(String nombre,
                   String fechaNacimiento,
                   String profesion,
                   double salario1,
                   double salario2,
                   double salario3) {

        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.profesion = profesion;
        this.salario1 = salario1;
        this.salario2 = salario2;
        this.salario3 = salario3;
    }

    public double calcularPromedio() {

        return (salario1
                + salario2
                + salario3) / 3;
    }

    public String estadoPrestamo() {

        if (calcularPromedio() > 3000000) {

            return "APROBADO";
        }

        return "RECHAZADO";
    }
}