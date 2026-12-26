import javax.swing.JOptionPane;

public class SwitchExpresiones {
    public static void main(String[] args) {
        int dato = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero entre 1-5: "));

        String mensaje = switch (dato) {
            case 1 -> "Es el numero 1";
            case 2 -> "Es el numero 2";
            case 3 -> "Es el numero 3";
            case 4 -> "Es el numero 4";
            case 5 -> "Es el numero 5";
            default -> "El numero no esta en el rango de 1-5";
        };

        JOptionPane.showMessageDialog(null, mensaje);
    }
}