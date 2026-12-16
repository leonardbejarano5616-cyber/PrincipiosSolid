package OpenClosed;

public class App {
    public static void main(String[] args){
        CalculadoraDeArea calculadora = new CalculadoraDeArea();

        FiguraAbstracta[] figuras ={
            new Rectangulo(2, 5),
            new Circulo(23.12),
            new Triangulo(5, 21.2)
        };
        for(FiguraAbstracta figura : figuras){
            System.out.println("Area: " + calculadora.calcularArea(figura));
        }
    }
}
