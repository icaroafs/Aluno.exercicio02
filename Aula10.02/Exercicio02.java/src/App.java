public class App {
    public static void main(String[] args) throws Exception {
        // 1. Instanciar o objeto (Criar o aluno na memória)
        Aluno aluno1 = new Aluno();

        // 2. Atribuir valores aos atributos
        aluno1.nome = "Icaro";
        aluno1.matricula = "12345678";
        aluno1.nota1 = 8.5;
        aluno1.nota2 = 5.0;

        // 3. Chamar o método que faz tudo aparecer na tela
        aluno1.exibirBoletim();
    }
}