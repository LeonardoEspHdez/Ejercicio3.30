package ejercicio3.pkg30;

/**
 *
 * @author Leonardo
 */
public class Rombo extends Cuadrilatero {
    
    public Rombo(double base, double altura) {
        super(base, altura);
    }
    
    public double area() {
        return getBase() * getAltura() / 2;
    }
}
