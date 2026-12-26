class Animal {
    String nombre;

    void comer() {
        System.out.println(nombre + " esta comiendo.");
    }
}

class Perro extends Animal {
    void ladrar() {
        System.out.println(nombre + " dice: guau.");
    }
}

public class Herencia {
    public static void main(String[] args) {
        Perro perro = new Perro();
        perro.nombre = "Rocky";
        perro.comer();
        perro.ladrar();
    }
}