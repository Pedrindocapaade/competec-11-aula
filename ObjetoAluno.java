class Aluno {
    String nome;
    double nota1;
    double nota2;
    double media;

    // Construtor
    public Aluno(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.media = (nota1 + nota2) / 2;
    }

    // Método para imprimir o nome e a média
    public void imprimirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Média: " + media);
    }
}

public class ObjetoAluno {
    public static void main(String[] args) {
        // Criando 5 objetos Aluno
        Aluno aluno1 = new Aluno("João", 7.5, 8.0);
        Aluno aluno2 = new Aluno("Maria", 6.0, 7.5);
        Aluno aluno3 = new Aluno("Pedro", 9.0, 8.5);
        Aluno aluno4 = new Aluno("Ana", 5.5, 6.0);
        Aluno aluno5 = new Aluno("Lucas", 8.0, 7.0);

        // Imprimindo as informações de cada aluno
        aluno1.imprimirInformacoes();
        aluno2.imprimirInformacoes();
        aluno3.imprimirInformacoes();
        aluno4.imprimirInformacoes();
        aluno5.imprimirInformacoes();
    }
}