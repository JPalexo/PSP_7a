// intervalo de prediccion del 70 %: sigma, Range, UPI y LPI
public class PredictionInterval {

    // sigma = raiz( suma((yi - b0 - b1 * xi)^2) / (n - 2) )
    public double calcularSigma(ListaEnlazada lista, double b0, double b1) {
        int n = lista.getTamano();
        double suma = 0;
        Nodo actual = lista.getCabeza();

        while (actual != null) {
            double diferencia = actual.getY() - b0 - b1 * actual.getX();
            suma = suma + diferencia * diferencia;
            actual = actual.getSiguiente();
        }

        return Math.sqrt(suma / (n - 2));
    }

    // Range = t(0.35, n - 2) * sigma
    //         * raiz(1 + 1/n + (xk - promX)^2 / suma((xi - promX)^2))
    public double calcularRange(ListaEnlazada lista, double xk,
            double sigma) {
        int n = lista.getTamano();
        double t = new SearchX().buscarX(0.35, n - 2);

        double sumaX = 0;
        Nodo actual = lista.getCabeza();

        while (actual != null) {
            sumaX = sumaX + actual.getX();
            actual = actual.getSiguiente();
        }

        double promX = sumaX / n;
        double sumaCuadrados = 0;
        actual = lista.getCabeza();

        while (actual != null) {
            double diferencia = actual.getX() - promX;
            sumaCuadrados = sumaCuadrados + diferencia * diferencia;
            actual = actual.getSiguiente();
        }

        double raiz = Math.sqrt(1 + 1.0 / n
                + (xk - promX) * (xk - promX) / sumaCuadrados);

        return t * sigma * raiz;
    }

    // limite de arriba del intervalo
    public double calcularUPI(double yk, double range) {
        return yk + range;
    }

    // limite de abajo del intervalo
    public double calcularLPI(double yk, double range) {
        return yk - range;
    }
}
