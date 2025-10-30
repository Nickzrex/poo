public class main2 {
    public static void main(String[] args) {
        atv2.Calculadora calc = new atv2.Calculadora();
        int soma = calc.somar(10, 5);
        int subtracao = calc.subtrair(10, 5);

        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
    }
}
