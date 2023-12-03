package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Funcionario;

public class FuncionarioTeste01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        funcionario.setNome("Itachi");
        funcionario.setIdade(33);
        funcionario.setSalarios(new double[]{1500, 2000, 3500.55});
        funcionario.imprime();
        System.out.println("Media "+funcionario.getMedia());
    }
}
