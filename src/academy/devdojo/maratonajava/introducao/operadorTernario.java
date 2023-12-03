package academy.devdojo.maratonajava.introducao;

public class operadorTernario {
    public static void main(String[] args) {
        //para substituir casos simples como if else simples
        double salario = 3000;
        String mensagemDoar = "Eu vou doar 500 pro DevDojo";
        String mensagemNaoDoar = "Ainda não tenho condições, mas terei";

        if(salario >= 5000) {
            System.out.println(mensagemDoar);;
        }else{
            System.out.println(mensagemNaoDoar);
        }

        //podemos substituir pela estrutura (condicao) ? verdadeiro : falso

        String resultado = salario > 5000 ? mensagemDoar : mensagemNaoDoar;

        System.out.println(resultado);

    }
}
