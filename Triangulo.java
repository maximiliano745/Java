public class Triangulo extends Figura {

    private final  double ladoa;
    private final  double ladob;
    private final double ladoc;

public Triangulo(double ladoa, double ladob, double ladoc) {
    this.ladoa = ladoa;
    this.ladob = ladob;
    this.ladoc = ladoc;
}

public double getLadoa() {
    return ladoa;
}

public double getLadob() {
    return ladob;
}

public double getLadoc() {
    return ladoc;
}

    @Override
    public double calcularArea() {
        return ladoa * ladob / 2;
    }

    @Override
    public double calcularPerimetro() {
        return ladoa + ladob + ladoc;
    }

}