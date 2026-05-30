import java.util.*;
public class printTable {
    public static void main(String[] args) {
        System.out.println("enter the number you want table of");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int mul = 1;

        for(int i = 1; i<=10;i++){
            mul = n*i;
            System.out.println(mul);
        }
    }
}
