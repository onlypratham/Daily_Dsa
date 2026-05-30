import java.util.*;
import javax.swing.JSpinner;
public class Main {
    public static void number_of_cookies(int number_of_ingredients, int magic_powder_in_gms, int[] ingredients_array, int[] required_ingredients_for_one_cookie){
        int start = 0;
        int end = 2000000000;
        int midpoint = (start+(start-end))/2;

        for (int i = 0; i < number_of_ingredients; i++) {
            
        }
        

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number of ingredients you want");
        int number_of_ingredients = sc.nextInt();
        System.out.print("enter the amount of magic powder you want in gms");
        int magic_powder_in_gms = sc.nextInt();

        int[] ingredients_array = new int[number_of_ingredients];

        System.out.println("Enter " + n + "elements");
            for (int i = 0; i < number_of_ingredients; i++) {
                ingredients_array[i]= sc.nextInt();
            }

         int[] required_ingredients_for_one_cookie = new int[number_of_ingredients];

        System.out.println("Enter " + n + "elements");
            for (int i = 0; i < number_of_ingredients; i++) {
                required_ingredients_for_one_cookie[i]= sc.nextInt();
            }


    }
}
