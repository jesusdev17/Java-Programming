interface Notificable {
    void enviar(String mensaje);
}

class CorreoNotificacion implements Notificable {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Correo enviado: " + mensaje);
    }
}

public class InterfazDemo {
    public static void main(String[] args) {
        Notificable canal = new CorreoNotificacion();
        canal.enviar("Reserva confirmada");
    }
}