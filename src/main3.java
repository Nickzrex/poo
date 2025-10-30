import java.util.Scanner;

public class main3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int num = leitor.nextInt();

        atv3.Dobro d1 = new atv3.Dobro(num);

        System.out.println("O dobro do numero é: " + d1.dobro());

        leitor.close();
    }
}