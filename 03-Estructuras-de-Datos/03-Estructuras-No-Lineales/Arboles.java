class Nodo {
    int valor;
    Nodo izq, der;

    Nodo(int valor) {
        this.valor = valor;
    }
}

public class Arboles {
    static void inOrden(Nodo nodo) {
        if (nodo == null) return;
        inOrden(nodo.izq);
        System.out.print(nodo.valor + " ");
        inOrden(nodo.der);
    }

    public static void main(String[] args) {
        Nodo raiz = new Nodo(10);
        raiz.izq = new Nodo(5);
        raiz.der = new Nodo(15);
        inOrden(raiz);
        System.out.println();
    }
}