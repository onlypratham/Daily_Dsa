import java.util.*;
public class to_vote {
    public static void vote_or_not(int age){
        if(age <18){
            System.out.print("You cannot vote.");
        }
        else{
            System.out.print("you can vote");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        vote_or_not(age);
    }
}
