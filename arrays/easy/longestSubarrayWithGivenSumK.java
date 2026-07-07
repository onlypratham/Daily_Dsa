public class longestSubarrayWithGivenSumK {
    public static int longestSubarraylengthbyhashing(int[] arr, int n, int ksum){
        int left =0, right = 0;
        int sum = arr[0];
        int maxLen = 0;
        while(right<n){
            while(left<=right && sum>ksum){
                
                sum -= arr[left];
                left ++;
            }
            if(sum ==ksum){
                maxLen = Math.max(maxLen, right - left +1);
            }
            right++;
            if(right<n ) {
                sum += arr[right];
            }
            
        }
        return maxLen;

    }
    public static void main(String[] args){
        int[] arr = {1,2,3,1,1,1,1,4,2,3};
        int ksum = 6;
        int longestsubarraylength = longestSubarraylengthbyhashing(arr, arr.length, ksum);
        System.out.print(longestsubarraylength);
    }
}
