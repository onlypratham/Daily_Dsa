import java.util.*;
public class numberAppearingones {

    public static int numAppearingOnesbylinearsearch(int arr[], int n) {
        
        for(int i = 0; i<n; i++){
            int num = arr[i];
            int count = 0;
            for(int j = 0; j<n; j++){
                if(arr[j] == num){
                    count++;
                }
            }
            
            if(count==1) return num;
           
        }
         return -1;
    }
    public static int numAppearingOnesbyhashing(int arr[], int n){
        int maxi = arr[0];
        for(int i=0; i<n; i++){
            maxi = Math.max(maxi, arr[i]);
        }
        int[] hash = new int[maxi+1];
        for(int i =0; i<n; i++){
            hash[arr[i]]++;
        }
        for(int i =0; i<n; i++){
            if(hash[arr[i]]==1){
                return arr[i];
            }
        }
        return -1;
    }
    public static int numAppearingOnesbymap(int[] arr, int n) {

    HashMap<Integer, Integer> map = new HashMap<>();

    // Store frequencies
    for (int i = 0; i < n; i++) {
        map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
    }

    // Find the element appearing once
    for (int i = 0; i < n; i++) {
        if (map.get(arr[i]) == 1) {
            return arr[i];
        }
    }

    return -1;
}
    public static int numAppearingOnesbyxor(int[] arr, int n){
        int xor = 0;
        for(int i =0; i<n; i++){
            xor = xor^ arr[i];
        
        }
        return xor;
    }
    public static void main(String[] args) {
        int arr[] = {4,1,2,1,2,4,3};
        int n = arr.length;


        int ans = numAppearingOnesbylinearsearch(arr, n);
        int ansbyhashing = numAppearingOnesbyhashing(arr,n);
        int ansbymap = numAppearingOnesbymap(arr,n);
        int ansbyxor = numAppearingOnesbyxor(arr,n);

        System.out.println(ans);
        System.out.println(ansbyhashing);

        
    }
}
