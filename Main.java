public class Main {
    public static void main(String[] args) {
        Cuadrado cuadrado = new Cuadrado(5);      // Lado = 5
        Circulo circulo = new Circulo(3);         // Radio = 3
        Triangulo triangulo = new Triangulo(4.0, 6.0, 5.0); // Base = 4, Altura = 6, Lado = 5
        
        System.out.println("Cuadrado lado: " + cuadrado.getLado());
        System.out.println("Círculo radio: " + circulo.getRadio());
        System.out.println("Triángulo base: " + triangulo.getLadoa() + ", altura: " + triangulo.getLadob()+ "Lado: "+triangulo.getLadoc());
        System.err.println("");
        System.out.println("Cuadrado área: " + cuadrado.calcularArea());
        System.out.println("Cuadrado perímetro: " + cuadrado.calcularPerimetro());

        System.out.println("Círculo área: " + circulo.calcularArea());
        System.out.println("Círculo perímetro: " + circulo.calcularPerimetro());

        System.out.println("Triángulo área: " + triangulo.calcularArea());
        System.out.println("Triángulo perímetro: " + triangulo.calcularPerimetro());
    }
}

