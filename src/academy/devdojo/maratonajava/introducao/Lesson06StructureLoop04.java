package academy.devdojo.maratonajava.introducao;

public class Lesson06StructureLoop04 {
    //Dado o valor de um carro, descubra em quantas vezes ele pode ser parcelado
    //Condição é que o valorParcela deve ser >= 1000
    public static void main(String[] args) {
        double valorCarro = 30000;

        for (int parcela = 1; parcela <= valorCarro; parcela++) {
            double valorParcela = valorCarro / parcela;
            if (valorParcela < 1000) {
                break;
            }
            System.out.println("parcela " + parcela + " R$ " + valorParcela);
        }
    }
}
