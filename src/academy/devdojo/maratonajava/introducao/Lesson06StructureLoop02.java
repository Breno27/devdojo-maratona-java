package academy.devdojo.maratonajava.introducao;

public class Lesson06StructureLoop02 {
    public static void main(String[] args) {
        //imprima todos os numeros pares até 1000000
        int count = 0;
        int umMilhao = 1000000;
        while (count <= umMilhao) {
            if (count % 2 == 0) {
                System.out.println(count);
            }
            count++;
        }

        count = 0;
        do {
            if (count % 2 == 0) {
                System.out.println(count);
            }
            count++;
        } while (count <= umMilhao);

        for (count = 0; count <= umMilhao; count++) {
            if (count % 2 == 0) {
                System.out.println(count);
            }
        }
    }
}
