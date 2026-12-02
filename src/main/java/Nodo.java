// un elemento de la lista enlazada: guarda un par (x, y) y el siguiente nodo
public class Nodo {

    private double x;
    private double y;
    private Nodo siguiente;

    public Nodo(double x, double y) {
        this.x = x;
        this.y = y;
        this.siguiente = null;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}
