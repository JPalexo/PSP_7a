// calcula la regresion lineal (b0, b1), la correlacion (r, r2) y la
// prediccion yk de una lista de pares (x, y)
public class EstimacionCorLineal {

    private double dblSumX;
    private double dblSumY;
    private double dblSumXY;
    private double dblSumXX;
    private double dblSumYY;
    private double dblAvgX;
    private double dblAvgY;
    private int intN;
    private double dblB1;
    private double dblRXY;
    private double dblB0;
    private double dblR;
    private double dblXk;
    private double dblYk;

    public EstimacionCorLineal(ListaEnlazada lista, double xk) {
        intN = lista.getTamano();
        dblXk = xk;
        dblSumX = sumX(lista);
        dblSumY = sumY(lista);
        dblSumXY = sumXY(lista);
        dblSumXX = sumXX(lista);
        dblSumYY = sumYY(lista);
        dblAvgX = getAvgX(lista);
        dblAvgY = getAvgY(lista);
    }

    public double sumX(ListaEnlazada lista) {
        double suma = 0;
        Nodo actual = lista.getCabeza();

        while (actual != null) {
            suma = suma + actual.getX();
            actual = actual.getSiguiente();
        }

        return suma;
    }

    public double sumY(ListaEnlazada lista) {
        double suma = 0;
        Nodo actual = lista.getCabeza();

        while (actual != null) {
            suma = suma + actual.getY();
            actual = actual.getSiguiente();
        }

        return suma;
    }

    public double sumXY(ListaEnlazada lista) {
        double suma = 0;
        Nodo actual = lista.getCabeza();

        while (actual != null) {
            suma = suma + (actual.getX() * actual.getY());
            actual = actual.getSiguiente();
        }

        return suma;
    }

    public double sumXX(ListaEnlazada lista) {
        double suma = 0;
        Nodo actual = lista.getCabeza();

        while (actual != null) {
            suma = suma + (actual.getX() * actual.getX());
            actual = actual.getSiguiente();
        }

        return suma;
    }

    public double sumYY(ListaEnlazada lista) {
        double suma = 0;
        Nodo actual = lista.getCabeza();

        while (actual != null) {
            suma = suma + (actual.getY() * actual.getY());
            actual = actual.getSiguiente();
        }

        return suma;
    }

    public double getAvgX(ListaEnlazada lista) {
        return sumX(lista) / lista.getTamano();
    }

    public double getAvgY(ListaEnlazada lista) {
        return sumY(lista) / lista.getTamano();
    }

    public double getB1() {
        double arriba = dblSumXY - (intN * dblAvgX * dblAvgY);
        double abajo = dblSumXX - (intN * dblAvgX * dblAvgX);
        dblB1 = arriba / abajo;
        return dblB1;
    }

    public double getB0() {
        dblB0 = dblAvgY - (getB1() * dblAvgX);
        return dblB0;
    }

    public double getRXY() {
        double arriba = (intN * dblSumXY) - (dblSumX * dblSumY);
        double abajoX = (intN * dblSumXX) - (dblSumX * dblSumX);
        double abajoY = (intN * dblSumYY) - (dblSumY * dblSumY);
        dblRXY = arriba / Math.sqrt(abajoX * abajoY);
        return dblRXY;
    }

    public double getR() {
        dblR = getRXY() * getRXY();
        return dblR;
    }

    public double getYk() {
        dblYk = getB0() + (getB1() * dblXk);
        return dblYk;
    }
}
