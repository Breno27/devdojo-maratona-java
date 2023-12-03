package academy.devdojo.maratonajava.introducao;

public class Lesson04Operators {
    public static void main(String[] args) {
        //aritimetic operators - * / %
        //comparsion logical operators == < > <= >= !=
        //more logical operators && (and) || (or)

        int number01 = 10;
        int number02 = 20;
        double result = number02 / (double) number01;
        System.out.println(result);

        int age = 29;
        float salary = 3500F;
        boolean isWithinTheLawMoreThanThirty = age >= 30 && salary >= 4612;
        boolean isWithinTheLawLessThanThirty = age < 30 && salary >= 3381;

        System.out.println("isWithinTheLawMoreThanThirty" + isWithinTheLawMoreThanThirty);
        System.out.println("isWithinTheLawLessThanThirty" + isWithinTheLawLessThanThirty);

        double currentAccountTotalAmount = 200;
        double savingsAccountTotalAmount = 10000;
        float playstationValue = 5000F;
        boolean isPlaystationFivePurchasable = currentAccountTotalAmount > playstationValue || savingsAccountTotalAmount > playstationValue;
        System.out.println("isPlaystationFivePurchasable" + isPlaystationFivePurchasable);

        // Assignment operators = += -= /= %=
        double bonus = 1800;
        bonus += 1000;
        bonus -= 1000;
        bonus *= 2;
        bonus /= 2;
        bonus %= 2;
        System.out.println(bonus);

        int counter = 0;
        counter +=1;
        counter++;
        counter--;
        ++counter;
        System.out.println(counter);

    }
}
