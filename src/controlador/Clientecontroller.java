package controlador;

import modelo.cliente;

public class Clientecontroller {

    public cliente crearCliente(
            String nombre,
            String fecha,
            String profesion,
            double salario1,
            double salario2,
            double salario3) {

        return new cliente(
                nombre,
                fecha,
                profesion,
                salario1,
                salario2,
                salario3
        );
    }
}