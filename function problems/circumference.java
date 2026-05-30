import java.util.Scanner;

public class circumference {
    public static void circumference_of_circle(int radius){
        double circ = 2*Math.PI*radius;
        System.out.print(circ);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int radius = sc.nextInt();
        circumference_of_circle(radius);
    }
}
