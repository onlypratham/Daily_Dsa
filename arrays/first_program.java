import java.util.Scanner;

public class first_program {
    public static void main(String[] args) {
        int[] marks = new int[20];
         marks[0] = 97;
         marks[1] = 98;
         marks[2] = 99;

        //  System.out.print(marks[0]);

         for(int i=0; i<3; i++){
            System.out.println(marks[i]);
         }

         int students[] = {1,2,3,4};
         for(int i=0; i<3; i++){
            System.out.println(students[i]);
         }
         Scanner sc = new Scanner(System.in);
         int size = sc.nextInt();
         int numbers[] = new int[size];

         for(int i=0; i<size; i++){
            numbers[i] = sc.nextInt();
         }
         for(int i=0; i<size; i++){
            System.out.println(numbers[i]);
         }
    }
}
