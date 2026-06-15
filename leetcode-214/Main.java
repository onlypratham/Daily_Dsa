public class Main {
    public static String shortestPalindrome(String s){
        String rev = new StringBuilder(s).reverse().toString();

        String temp = s + "#" + rev; 
        int[] lps = new int[temp.length()];
        
        for(int i = 1; i< temp.length(); i++){
            int j = lps[i-1];

            while(j>0 && temp.charAt(i) != temp.charAt(j)){
                j = lps[j-1];
            }

            if (temp.charAt(i) == temp.charAt(j)){
                j++;
            }
            lps[i] = j;
        }
        int palPrefixLen = lps[temp.length() -1];

        String suffix  = s.substring(palPrefixLen);
        String prefixToAdd = new StringBuilder(suffix).reverse().toString();

        return prefixToAdd + s;
        }
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String s = sc.nextLine();
            System.out.println(shortestPalindrome(s));
            sc.close();
        }
}
