
public class concatenateNonZeroDigit {
    public static int concatenateNonZeroDigitandSum(int n){
        int p = 1;
        int x = 0;
        int sum = 0;

        while(n>0){
            int digit = n%10;
            sum = sum+digit;
            if(digit!=0){
                x = x+digit *p;
                p*=10;
            }
            n/=10;
        }
        return x*sum;
    }
    public static void main(String[] args) {
        int n = 10203004;

        int ans = concatenateNonZeroDigitandSum(n);
        System.out.print(ans);
    }
}
