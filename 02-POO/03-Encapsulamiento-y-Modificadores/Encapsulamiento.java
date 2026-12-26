public class Encapsulamiento {
    private String titular;
    private double saldo;

    public Encapsulamiento(String titular, double saldoInicial) {
        setTitular(titular);
        setSaldo(saldoInicial);
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular != null && !titular.isBlank()) {
            this.titular = titular.trim();
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        }
    }

    public void depositar(double monto) {
        if (monto > 0) {
            setSaldo(this.saldo + monto);
        }
    }

    public boolean retirar(double monto) {
        if (monto > 0 && monto <= this.saldo) {
            setSaldo(this.saldo - monto);
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Encapsulamiento cuenta = new Encapsulamiento("Jesus", 100);
        cuenta.depositar(50);
        cuenta.retirar(30);

        cuenta.setTitular("Jesus Arica");
        cuenta.setSaldo(250);

        System.out.println("Titular: " + cuenta.getTitular() + " | Saldo: " + cuenta.getSaldo());
    }
}