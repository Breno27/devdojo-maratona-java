package academy.devdojo.maratonajava.introducao;

public class Lesson07Arrays02 {
    public static void main(String[] args) {
        // byte, short, int, long, floar e double 0
        //char '\u0000' ' '
        // boolean false
        // String null

        String[] nomes = new String[4];
        nomes[0] = "Daron Malakian";
        nomes[1] = "Jhon Dolmaian";
        nomes[2] = "Serj Tankian";
        nomes[3] = "Shavo Odajian";

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
}
