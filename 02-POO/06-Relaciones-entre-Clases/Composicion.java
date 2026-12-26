class Motor {
    void encender() {
        System.out.println("Motor encendido.");
    }
}

class Auto {
    private final Motor motor = new Motor();

    void arrancar() {
        motor.encender();
    }
}

public class Composicion {
    public static void main(String[] args) {
        Auto auto = new Auto();
        auto.arrancar();
    }
}