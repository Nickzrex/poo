public class atv17 {
    double peso;
    double altura;

    public atv17(double peso, double altura) {
        this.peso = peso;
        this.altura = altura;
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }
}

