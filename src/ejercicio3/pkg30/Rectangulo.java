package ejercicio3.pkg30;

/**
 *
 * @author Leonardo
 */
public class Rectangulo extends Cuadrilatero {

    public Rectangulo(double base, double altura) {
        super(base, altura);
    }

    public double area() {
        return getBase() * getAltura();
    }
}
