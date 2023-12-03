package academy.devdojo.maratonajava.introducao;

public class Lesson05ConditionalStructure {
    public static void main(String[] args) {

        int age = 15;
        boolean isAuthorizedBuyDrink = age >= 18;
        if (isAuthorizedBuyDrink) {
            System.out.println("OK, you can buy alcoholic drink");
        }

        if (isAuthorizedBuyDrink == false) {
            System.out.println("You can not to buy alcoholic drink");
        }



        System.out.println("Out if");
    }
}
