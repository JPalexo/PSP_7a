// lista enlazada de pares (x, y); se agrega siempre al final
public class ListaEnlazada {

    private Nodo cabeza;
    private Nodo ultimo;
    private int tamano;

    public ListaEnlazada() {
        cabeza = null;
        ultimo = null;
        tamano = 0;
    }

    public void agregar(double x, double y) {
        Nodo nuevo = new Nodo(x, y);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }

        ultimo = nuevo;
        tamano = tamano + 1;
    }

    public Nodo getCabeza() {
        return cabeza;
    }

    public int getTamano() {
        return tamano;
    }
}
