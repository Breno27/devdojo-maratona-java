package academy.devdojo.maratonajava.introducao;

public class Lesson02PrimitiveTypes {
    public static void main(String[] args) {
        // int, double, float, char, byte, short, long, boolean
        int age = (int) 10000000000L;
        long bigNumber = 100000L;
        double salaryDouble = 2000.0;
        float salaryFloat = (float) 2500.0D;
        byte ageByte = 10;
        short ageShort = 32000;
        boolean verdadeiro = true;
        boolean falso = false;
        char caractere = '\u0041';
        String name = "Goku";

        System.out.println("You is " + age + " years old");
        System.out.println(falso);
        System.out.println("char " + caractere);
        System.out.println(salaryFloat);
        System.out.println("Hi, my name is " + name);
    }
}
