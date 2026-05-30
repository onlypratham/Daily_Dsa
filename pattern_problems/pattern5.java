package pattern_problems;
public class pattern5 {
    public static void main(String[] args) {
       int n = 4;

       for(int row = 1; row<=n; row++){
            for(int col1 = 1; col1>n-row ; col1++){
                System.out.print(" ");
            }
            for(int col2 = 1; col2<=row; col2++){
                System.out.print("*");
            }
            System.out.println(" ");
       }
    }
}
