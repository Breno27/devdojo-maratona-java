package academy.devdojo.maratonajava.introducao;

/*
Pratice

Create variables for the camps describe below between <> and print the mensage:

I <name>, living in address <address>,
I confirm that I receive the salary of <salary>, in date <date>
*/

public class Lesson03PrimitiveTypesExercicies {
    public static void main(String[] args) {
        String name = "Breno";
        String address = "1875 CENTURY PARK E, Los Angeles";
        String reciveSalaryDate = "05/05/205";
        double salary = 5000;
        String finalMensage = "I " + name + ", living in address " + address + ", " +
                "i confirm that i recive the salary of " + salary + ", in date " + reciveSalaryDate;

        System.out.println(finalMensage);
    }
}
