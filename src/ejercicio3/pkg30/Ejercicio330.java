package ejercicio3.pkg30;

/**
 *
 * @author Leonardo
 */
public class Ejercicio330 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Rectangulo rectangulo = new Rectangulo(10, 5);
        Cuadrado cuadrado = new Cuadrado(6);
        Rombo rombo = new Rombo(8, 5);
        Trapezoide trapezoide = new Trapezoide(10, 6, 4);

        System.out.println("Area del rectangulo: " + rectangulo.area());
        System.out.println("Area del cuadrado: " + cuadrado.area());
        System.out.println("Area del rombo: " + rombo.area());
        System.out.println("Area del trapezoide: " + trapezoide.area());
    }

}
