import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.io.File;

// pruebas del programa 7; los valores esperados de los tests 1 y 2 son los
// de la Tabla 2 del 7a; los de los tests 3 y 4 los calculo el orquestador
// con los datos de Inge. Tambien se conservan las pruebas del 3a y del 6a
public class A7Test {

    // arma la lista de una prueba a partir de sus dos columnas
    private ListaEnlazada leerLista(String archivoX, String archivoY) {
        Input input = new Input();
        Data data = new Data();
        String[] x = data.saveData(input.readData(archivoX));
        String[] y = data.saveData(input.readData(archivoY));

        ListaEnlazada lista = new ListaEnlazada();
        for (int i = 0; i < x.length; i++) {
            lista.agregar(Double.parseDouble(x[i]), Double.parseDouble(y[i]));
        }

        return lista;
    }

    private ListaEnlazada lista1() {
        return leerLista("data/proxy_estimado.txt",
                "data/real_modificado.txt");
    }

    private ListaEnlazada lista2() {
        return leerLista("data/proxy_estimado.txt", "data/horas_reales.txt");
    }

    private ListaEnlazada lista3() {
        return leerLista("data/mis_proxy.txt", "data/mis_loc.txt");
    }

    private ListaEnlazada lista4() {
        return leerLista("data/mis_proxy.txt", "data/mis_horas.txt");
    }

    private double tailArea(ListaEnlazada lista, double xk) {
        EstimacionCorLineal estimacion = new EstimacionCorLineal(lista, xk);
        Significance significance = new Significance();
        int n = lista.getTamano();
        double x = significance.calcularX(estimacion.getRXY(), n);
        return significance.calcularTailArea(x, n);
    }

    private double range(ListaEnlazada lista, double xk) {
        EstimacionCorLineal estimacion = new EstimacionCorLineal(lista, xk);
        PredictionInterval intervalo = new PredictionInterval();
        double sigma = intervalo.calcularSigma(lista, estimacion.getB0(),
                estimacion.getB1());
        return intervalo.calcularRange(lista, xk, sigma);
    }

    private double upi(ListaEnlazada lista, double xk) {
        double yk = new EstimacionCorLineal(lista, xk).getYk();
        return new PredictionInterval().calcularUPI(yk, range(lista, xk));
    }

    private double lpi(ListaEnlazada lista, double xk) {
        double yk = new EstimacionCorLineal(lista, xk).getYk();
        return new PredictionInterval().calcularLPI(yk, range(lista, xk));
    }

    // Test 1: proxy estimado -> tamano real (xk = 386)

    @Test
    void test1R() {
        assertEquals(0.954496574,
                new EstimacionCorLineal(lista1(), 386).getRXY(), 0.000001);
    }

    @Test
    void test1R2() {
        assertEquals(0.91106371,
                new EstimacionCorLineal(lista1(), 386).getR(), 0.000001);
    }

    @Test
    void test1TailArea() {
        assertEquals(1.77517E-05, tailArea(lista1(), 386), 0.0000001);
    }

    @Test
    void test1B0() {
        assertEquals(-22.55253275,
                new EstimacionCorLineal(lista1(), 386).getB0(), 0.000001);
    }

    @Test
    void test1B1() {
        assertEquals(1.727932426,
                new EstimacionCorLineal(lista1(), 386).getB1(), 0.000001);
    }

    @Test
    void test1Yk() {
        assertEquals(644.4293838,
                new EstimacionCorLineal(lista1(), 386).getYk(), 0.000001);
    }

    // el PDF da 230.0017197; la diferencia viene de la precision de t(0.35)
    @Test
    void test1Range() {
        assertEquals(230.0017197, range(lista1(), 386), 0.001);
    }

    @Test
    void test1UPI() {
        assertEquals(874.4311035, upi(lista1(), 386), 0.001);
    }

    @Test
    void test1LPI() {
        assertEquals(414.427664, lpi(lista1(), 386), 0.001);
    }

    // Test 2: proxy estimado -> horas reales (xk = 386)

    @Test
    void test2R() {
        assertEquals(0.933306898,
                new EstimacionCorLineal(lista2(), 386).getRXY(), 0.000001);
    }

    @Test
    void test2R2() {
        assertEquals(0.871061766,
                new EstimacionCorLineal(lista2(), 386).getR(), 0.000001);
    }

    @Test
    void test2TailArea() {
        assertEquals(7.98203E-05, tailArea(lista2(), 386), 0.0000001);
    }

    @Test
    void test2B0() {
        assertEquals(-4.038881575,
                new EstimacionCorLineal(lista2(), 386).getB0(), 0.000001);
    }

    @Test
    void test2B1() {
        assertEquals(0.16812665,
                new EstimacionCorLineal(lista2(), 386).getB1(), 0.000001);
    }

    @Test
    void test2Yk() {
        assertEquals(60.85800528,
                new EstimacionCorLineal(lista2(), 386).getYk(), 0.000001);
    }

    // el PDF da 27.55764748; la diferencia viene de la precision de t(0.35)
    @Test
    void test2Range() {
        assertEquals(27.55764748, range(lista2(), 386), 0.001);
    }

    @Test
    void test2UPI() {
        assertEquals(88.41565276, upi(lista2(), 386), 0.001);
    }

    @Test
    void test2LPI() {
        assertEquals(33.3003578, lpi(lista2(), 386), 0.001);
    }

    // Test 3: mi proxy estimado -> mis LOC reales (xk = 400)

    @Test
    void test3R() {
        assertEquals(0.9716580697,
                new EstimacionCorLineal(lista3(), 400).getRXY(), 0.000001);
    }

    @Test
    void test3R2() {
        assertEquals(0.9441194045,
                new EstimacionCorLineal(lista3(), 400).getR(), 0.000001);
    }

    @Test
    void test3TailArea() {
        assertEquals(0.151929, tailArea(lista3(), 400), 0.00001);
    }

    @Test
    void test3B0() {
        assertEquals(119.6491228,
                new EstimacionCorLineal(lista3(), 400).getB0(), 0.000001);
    }

    @Test
    void test3B1() {
        assertEquals(0.2092105263,
                new EstimacionCorLineal(lista3(), 400).getB1(), 0.000001);
    }

    @Test
    void test3Yk() {
        assertEquals(203.3333333,
                new EstimacionCorLineal(lista3(), 400).getYk(), 0.000001);
    }

    @Test
    void test3Range() {
        assertEquals(28.44174, range(lista3(), 400), 0.001);
    }

    @Test
    void test3UPI() {
        assertEquals(231.77508, upi(lista3(), 400), 0.001);
    }

    @Test
    void test3LPI() {
        assertEquals(174.89159, lpi(lista3(), 400), 0.001);
    }

    // Test 4: mi proxy estimado -> mis horas reales (xk = 400)

    @Test
    void test4R() {
        assertEquals(-0.9862413826,
                new EstimacionCorLineal(lista4(), 400).getRXY(), 0.000001);
    }

    @Test
    void test4R2() {
        assertEquals(0.9726720648,
                new EstimacionCorLineal(lista4(), 400).getR(), 0.000001);
    }

    @Test
    void test4TailArea() {
        assertEquals(0.105726, tailArea(lista4(), 400), 0.00001);
    }

    @Test
    void test4B0() {
        assertEquals(20.15789474,
                new EstimacionCorLineal(lista4(), 400).getB0(), 0.000001);
    }

    @Test
    void test4B1() {
        assertEquals(-0.02039473684,
                new EstimacionCorLineal(lista4(), 400).getB1(), 0.000001);
    }

    @Test
    void test4Yk() {
        assertEquals(12.0,
                new EstimacionCorLineal(lista4(), 400).getYk(), 0.000001);
    }

    @Test
    void test4Range() {
        assertEquals(1.910266, range(lista4(), 400), 0.001);
    }

    @Test
    void test4UPI() {
        assertEquals(13.910266, upi(lista4(), 400), 0.001);
    }

    @Test
    void test4LPI() {
        assertEquals(10.089734, lpi(lista4(), 400), 0.001);
    }

    // partes sueltas

    @Test
    void xDeSignificanciaTest1() {
        assertEquals(9.052736,
                new Significance().calcularX(0.954496574, 10), 0.00001);
    }

    @Test
    void tDe035ConOchoGrados() {
        assertEquals(1.108146, new SearchX().buscarX(0.35, 8), 0.00001);
    }

    // exacto: tan(0.35 * pi) = 1.9626105
    @Test
    void tDe035ConUnGrado() {
        assertEquals(1.962611, new SearchX().buscarX(0.35, 1), 0.00001);
    }

    @Test
    void upiYLpiSumanYRestan() {
        PredictionInterval intervalo = new PredictionInterval();
        assertEquals(15, intervalo.calcularUPI(10, 5), 0.00001);
        assertEquals(5, intervalo.calcularLPI(10, 5), 0.00001);
    }

    // lista enlazada y sumas (del 3a)

    @Test
    void listaNuevaEstaVacia() {
        ListaEnlazada lista = new ListaEnlazada();
        assertEquals(0, lista.getTamano());
        assertNull(lista.getCabeza());
    }

    @Test
    void listaGuardaLosParesEnOrden() {
        ListaEnlazada lista = new ListaEnlazada();
        lista.agregar(1.5, 2.5);
        lista.agregar(3.0, 4.0);

        assertEquals(2, lista.getTamano());
        assertEquals(1.5, lista.getCabeza().getX(), 0.0001);
        assertEquals(2.5, lista.getCabeza().getY(), 0.0001);
        assertEquals(3.0, lista.getCabeza().getSiguiente().getX(), 0.0001);
        assertNull(lista.getCabeza().getSiguiente().getSiguiente());
    }

    @Test
    void laListaTieneLosDiezProgramas() {
        assertEquals(10, lista1().getTamano());
    }

    @Test
    void sumasDeLaLista() {
        ListaEnlazada lista = new ListaEnlazada();
        lista.agregar(1, 2);
        lista.agregar(3, 4);
        EstimacionCorLineal estimacion = new EstimacionCorLineal(lista, 0);

        assertEquals(4, estimacion.sumX(lista), 0.0001);
        assertEquals(6, estimacion.sumY(lista), 0.0001);
        assertEquals(14, estimacion.sumXY(lista), 0.0001);
        assertEquals(10, estimacion.sumXX(lista), 0.0001);
        assertEquals(20, estimacion.sumYY(lista), 0.0001);
        assertEquals(2, estimacion.getAvgX(lista), 0.0001);
        assertEquals(3, estimacion.getAvgY(lista), 0.0001);
    }

    // Simpson y gamma (del 5a y 6a)

    @Test
    void integrarTabla1Test1() {
        assertEquals(0.35006, new Logic().integrar(1.1, 9), 0.00001);
    }

    @Test
    void integrarTabla1Test2() {
        assertEquals(0.36757, new Logic().integrar(1.1812, 10), 0.00001);
    }

    @Test
    void integrarConValorDeTablaT() {
        assertEquals(0.45, new Logic().integrar(6.314, 1), 0.00001);
    }

    @Test
    void integrarDeCeroACeroEsCero() {
        assertEquals(0, new Logic().integrar(0, 9), 0.00001);
    }

    @Test
    void searchXTabla1Del6a() {
        assertEquals(0.55338, new SearchX().buscarX(0.20, 6), 0.00001);
        assertEquals(1.75305, new SearchX().buscarX(0.45, 15), 0.00001);
    }

    // con p chico la busqueda pasa por x = 0 (1.0, 0.5, 0.0, 0.25, ...)
    @Test
    void buscarXPasaPorCero() {
        assertEquals(0.02613, new SearchX().buscarX(0.01, 6), 0.00001);
    }

    @Test
    void resultadoDeLaPasadaTabla2Del5a() {
        SimpsonIntegration simpson = new SimpsonIntegration();
        assertEquals(0.11, simpson.computeW(10, 1.1), 0.00001);
        double[] xi = simpson.computeXi(10);
        simpson.computeFirstBaseTerms(10, xi, 9);
        assertEquals(-5, simpson.computeExponent(9), 0.00001);
        assertEquals(0.38803, simpson.computeCoefficient(9), 0.00001);
        simpson.computeFxi(10);
        simpson.computeFinalTerms(10);
        assertEquals(0.3500589, simpson.computeFinalValue(10), 0.0000001);
    }

    @Test
    void coeficienteConDofPar() {
        assertEquals(0.38911, new SimpsonIntegration().computeCoefficient(10),
                0.00001);
    }

    @Test
    void gammaDeCinco() {
        assertEquals(24, new GammaFunction().computeIntGamma(5), 0.00001);
    }

    @Test
    void gammaDeNueveMedios() {
        assertEquals(11.63173, new GammaFunction().computeDblGamma(4.5),
                0.00001);
    }

    // entrada y salida

    @Test
    void inputConArchivoInexistenteDevuelveVacio() {
        Input input = new Input();
        assertEquals("", input.readData("data/no_existe.txt"));
    }

    @Test
    void dataSeparaPorRenglon() {
        Data data = new Data();
        String[] datos = data.saveData("10\n20\n30\n");
        assertEquals(3, datos.length);
        assertEquals("20", datos[1]);
    }

    @Test
    void outputEscribeElArchivo() {
        Output output = new Output();
        Input input = new Input();
        output.writeData("data/prueba_out.txt", "hola\n");
        assertEquals("hola\n", input.readData("data/prueba_out.txt"));
    }

    @Test
    void outputConRutaInvalidaNoTruena() {
        new Output().writeData("carpeta_que_no_existe/prueba.txt", "hola\n");
        assertTrue(new File("carpeta_que_no_existe").exists() == false);
    }

    // programa completo

    @Test
    void appConUnaPruebaEscribeSuArchivo() {
        new File("data/out_test2.txt").delete();
        App.main(new String[] {"2"});
        Input input = new Input();
        assertTrue(input.readData("data/out_test2.txt").startsWith("Test 2"));
    }

    @Test
    void appSinParametroCorreLasCuatro() {
        for (int i = 1; i <= 4; i++) {
            new File("data/out_test" + i + ".txt").delete();
        }
        App.main(new String[] {});
        for (int i = 1; i <= 4; i++) {
            assertTrue(new File("data/out_test" + i + ".txt").exists());
        }
    }

    @Test
    void appConNumeroCeroNoCorreNada() {
        new File("data/out_test1.txt").delete();
        App.main(new String[] {"0"});
        assertTrue(new File("data/out_test1.txt").exists() == false);
    }

    @Test
    void appConNumeroCincoNoCorreNada() {
        new File("data/out_test1.txt").delete();
        App.main(new String[] {"5"});
        assertTrue(new File("data/out_test1.txt").exists() == false);
    }

    // App solo tiene main, pero tambien se puede crear un objeto App
    @Test
    void appSePuedeCrear() {
        assertTrue(new App() != null);
    }
}
