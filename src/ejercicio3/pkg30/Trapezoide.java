package ejercicio3.pkg30;

/**
 *
 * @author Leonardo
 */
public class Trapezoide extends Cuadrilatero {

    private double baseMenor;

    public Trapezoide(double baseMayor, double baseMenor, double altura) {
        super(baseMayor, altura);
        this.baseMenor = baseMenor;
    }

    public double area() {
        return ((getBase() + baseMenor) / 2.0) * getAltura();
    }
}