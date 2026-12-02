// significancia de la correlacion: que tan probable es que la r salga
// por azar (tail area)
public class Significance {

    // x = |r| * raiz(n - 2) / raiz(1 - r^2)
    public double calcularX(double r, int n) {
        return Math.abs(r) * Math.sqrt(n - 2) / Math.sqrt(1 - r * r);
    }

    // integra la t de 0 a x con dof = n - 2; tail area = 1 - 2p
    public double calcularTailArea(double x, int n) {
        double p = new Logic().integrar(x, n - 2);
        return 1 - 2 * p;
    }
}
