import java.util.*;
public class greater_number {
    public static void greater(int a, int b){
        if(a>b){
            System.out.print(a+" is greater than " + b);
        }
        else if (a==b){
            System.out.print(a + "is equal to " + b);
        }
        else{
            System.out.print(b+" is greater than "+ a);
        }
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();
       int b = sc.nextInt();
       greater(a,b);

    }
}
