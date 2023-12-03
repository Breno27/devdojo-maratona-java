package academy.devdojo.maratonajava.introducao;

public class Lesson06StructureLoop {
    public static void main(String[] args) {
        //whilde, do while, for
        int count = 0;
        while (count < 10) {
            System.out.println(++count);
        }
        count = 0;
        do {
            System.out.println("inside do while " + ++count);
        } while (count < 10);

        for (count = 0; count < 10; count++) {
            System.out.println("For " + count);
        }
    }
}
