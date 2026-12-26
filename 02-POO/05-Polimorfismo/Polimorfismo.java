class Empleado {
    String nombre;

    Empleado(String nombre) {
        this.nombre = nombre;
    }

    double calcularPago() {
        return 0;
    }
}

class EmpleadoFijo extends Empleado {
    private final double sueldoMensual;

    EmpleadoFijo(String nombre, double sueldoMensual) {
        super(nombre);
        this.sueldoMensual = sueldoMensual;
    }

    @Override
    double calcularPago() {
        return sueldoMensual;
    }
}

class EmpleadoPorHora extends Empleado {
    private final int horas;
    private final double tarifa;

    EmpleadoPorHora(String nombre, int horas, double tarifa) {
        super(nombre);
        this.horas = horas;
        this.tarifa = tarifa;
    }

    @Override
    double calcularPago() {
        return horas * tarifa;
    }
}

public class Polimorfismo {
    public static void main(String[] args) {
        Empleado[] equipo = {
            new EmpleadoFijo("Ana", 2400),
            new EmpleadoPorHora("Luis", 40, 35)
        };

        for (Empleado e : equipo) {
            System.out.println(e.nombre + " -> Pago: " + e.calcularPago());
        }
    }
}