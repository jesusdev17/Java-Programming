public class ModificadoresAcceso {
    public String publico = "Visible desde cualquier clase";
    protected String protegido = "Visible en el paquete y subclases";
    String paquete = "Visible solo en el mismo paquete (default)";
    private String privado = "Visible solo dentro de esta clase";

    public static void main(String[] args) {
        ModificadoresAcceso m = new ModificadoresAcceso();
        System.out.println(m.publico);
        System.out.println(m.protegido);
        System.out.println(m.paquete);
        System.out.println(m.privado);
    }
}