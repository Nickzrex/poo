public class atv5 {
    public static class alunos {
        String nome;

        double nota;
        double nota2;
        double nota3;

        public alunos(String nome, double nota, double nota2, double nota3) {
            this.nome = nome;
            this.nota = nota;
            this.nota2 = nota2;
            this.nota3 = nota3;

        }

        public double calcularMedia() {
            return (nota + nota2 + nota3) / 3;

        }

        public void exibirMedia() {
            System.out.println("A média do aluno " + nome + " é: " + calcularMedia());
        }
    }
}
