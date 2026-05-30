package pattern_problems;
public class pattern3 {
    public static void main(String[] args) {
       int n = 4;

       for(int row = 1; row<=n; row++){
            for(int col = 1; col<=row; col++){
                System.out.print("*");
            }
            System.out.println(" ");
       }
    }
}
