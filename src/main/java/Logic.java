// arma cada prueba de la Tabla 2: lee x, y y xk, llena la lista enlazada,
// calcula correlacion, significancia, regresion e intervalo de prediccion
// y escribe el resultado
public class Logic {

    private int intNumSeg;
    private double dblE;
    private int intDOF;
    private double dblX;

    public void logic1a(int prueba) {
        Input input = new Input();
        Data data = new Data();
        Output output = new Output();

        String[] archivosX = {"data/proxy_estimado.txt",
            "data/proxy_estimado.txt", "data/mis_proxy.txt",
            "data/mis_proxy.txt"};
        String[] archivosY = {"data/real_modificado.txt",
            "data/horas_reales.txt", "data/mis_loc.txt",
            "data/mis_horas.txt"};
        String[] archivosXk = {"data/xk.txt", "data/xk.txt",
            "data/mi_xk.txt", "data/mi_xk.txt"};

        String[] arrDataX = data.saveData(
                input.readData(archivosX[prueba - 1]));
        String[] arrDataY = data.saveData(
                input.readData(archivosY[prueba - 1]));
        String[] arrDataXk = data.saveData(
                input.readData(archivosXk[prueba - 1]));
        double xk = Double.parseDouble(arrDataXk[0]);

        ListaEnlazada lista = new ListaEnlazada();

        for (int i = 0; i < arrDataX.length; i++) {
            lista.agregar(Double.parseDouble(arrDataX[i]),
                    Double.parseDouble(arrDataY[i]));
        }

        int n = lista.getTamano();
        EstimacionCorLineal estimacion = new EstimacionCorLineal(lista, xk);
        Significance significance = new Significance();
        PredictionInterval intervalo = new PredictionInterval();

        // en el 3a getRXY() es r y getR() es r2
        double r = estimacion.getRXY();
        double r2 = estimacion.getR();
        double tailArea = significance.calcularTailArea(
                significance.calcularX(r, n), n);
        double b0 = estimacion.getB0();
        double b1 = estimacion.getB1();
        double yk = estimacion.getYk();
        double sigma = intervalo.calcularSigma(lista, b0, b1);
        double range = intervalo.calcularRange(lista, xk, sigma);
        double upi = intervalo.calcularUPI(yk, range);
        double lpi = intervalo.calcularLPI(yk, range);

        String resultado = String.format("Test %d\n"
                + "r = %.9f\nr2 = %.9f\ntail area = %.6E\n"
                + "b0 = %.6f\nb1 = %.6f\nyk = %.6f\n"
                + "Range = %.6f\nUPI = %.6f\nLPI = %.6f",
                prueba, r, r2, tailArea, b0, b1, yk, range, upi, lpi);

        System.out.println(resultado);
        output.writeData("data/out_test" + prueba + ".txt", resultado + "\n");
    }

    // duplica los segmentos hasta que dos resultados seguidos difieran
    // menos que el error aceptable
    public double integrar(double x, int dof) {
        dblX = x;
        intDOF = dof;
        intNumSeg = 10;
        dblE = 0.00001;

        double anterior = calcularPasada();
        intNumSeg = intNumSeg * 2;
        double actual = calcularPasada();

        while (Math.abs(actual - anterior) > dblE) {
            anterior = actual;
            intNumSeg = intNumSeg * 2;
            actual = calcularPasada();
        }

        return actual;
    }

    // una pasada de Simpson con los segmentos actuales
    private double calcularPasada() {
        SimpsonIntegration simpson = new SimpsonIntegration();

        simpson.computeW(intNumSeg, dblX);
        double[] xi = simpson.computeXi(intNumSeg);
        simpson.computeFirstBaseTerms(intNumSeg, xi, intDOF);
        simpson.computeExponent(intDOF);
        simpson.computeCoefficient(intDOF);
        simpson.computeFxi(intNumSeg);
        simpson.computeFinalTerms(intNumSeg);

        return simpson.computeFinalValue(intNumSeg);
    }
}
