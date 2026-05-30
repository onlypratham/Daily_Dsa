import java.util.*;

public class Main {
    public static void solution(int n, int[] arr){
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int maxlen = 0;

        for(int right = 0; right < n; right++){
            freq.put(arr[right], freq.getOrDefault(arr[right], 0) + 1);

            while(true){
                int min = Collections.min(freq.keySet());
                int max = Collections.max(freq.keySet());

                if(max - min <= 1) break;

                freq.put(arr[left], freq.get(arr[left]) - 1);
                if(freq.get(arr[left]) == 0){
                    freq.remove(arr[left]);
                }
                left++;
            }

            maxlen = Math.max(maxlen, right - left + 1);
        }

        System.out.println(maxlen);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt(); 
        }

        solution(n, arr); // ✅ THIS WAS MISSING
    }
}