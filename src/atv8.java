public class atv8 {
    public static int fatorial(int n) {
        int resultado = 1;

        // Multiplica todos os números de 1 até n
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }

        return resultado;
    }
}

