package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Aluno;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Local;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Professor;
import academy.devdojo.maratonajava.javacore.Gassociacao.dominio.Seminario;


public class AssociacaoTeste {
    public static void main(String[] args) {
//      Local local = new Local("Rua das laranjeiras"); na linha 18 - new é sempre retorna um objeto, então pode ser declarado direto na linha 18 pois dentro da classe referencia a classe Local e seu construtor pode ser criado somente com esse atributo
        Aluno aluno = new Aluno("Luffy", 17);
        Aluno aluno1 = new Aluno("Luffy", 17);
        Aluno aluno2 = new Aluno("Luffy", 17);
        Professor professor = new Professor("Barba Branca", "Pirata");
        Aluno[] alunosParaSeminario = {aluno, aluno1, aluno2};

        Seminario seminarioEscolhido = new Seminario("Onde achar one piece", new Local("Rua das laranjeiras"));
        seminarioEscolhido.setAlunos(alunosParaSeminario);

//      Seminario[] seminariosEscolhidos = {seminario}; assim como no comentário acima o array pode ser inicializado direto na chamada do setSeminarios, para resumir o código

        professor.setSeminarios(new Seminario[] {seminarioEscolhido});

        professor.imprime();
        
    }
}
