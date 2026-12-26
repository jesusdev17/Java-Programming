import javax.swing.JOptionPane;

public class IfElse {
    public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));

        if (numero > 0) {
            JOptionPane.showMessageDialog(null, "El numero es positivo");
        } else if (numero < 0) {
            JOptionPane.showMessageDialog(null, "El numero es negativo");
        } else {
            JOptionPane.showMessageDialog(null, "El numero es cero");
        }
    }
}