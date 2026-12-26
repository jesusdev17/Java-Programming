class Estilista {
    String nombre;

    Estilista(String nombre) {
        this.nombre = nombre;
    }
}

class Salon {
    String nombre;
    Estilista[] equipo;

    Salon(String nombre, Estilista[] equipo) {
        this.nombre = nombre;
        this.equipo = equipo;
    }
}

public class Agregacion {
    public static void main(String[] args) {
        Estilista e1 = new Estilista("Alessia");
        Estilista e2 = new Estilista("Valeria");

        Salon salon = new Salon("Salon de Alessia", new Estilista[]{e1, e2});
        System.out.println(salon.nombre + " -> " + salon.equipo[0].nombre + ", " + salon.equipo[1].nombre);
    }
}