
import java.util.*;

public class sortedArrayUnion {
    public static void union(int arr1[], int arr2[], int n, int m){
        int i = 0; 
        int j = 0;
        ArrayList<Integer> unionArr = new ArrayList<>();
        while(i<n && j<m){
            if(arr1[i]<= arr2[j]){
                if(unionArr.size() == 0 || unionArr.get(unionArr.size()-1)!=arr1[i]){
                    unionArr.add(arr1[i]);
                }
                i++;
            } else{
                if(unionArr.size()==0 || unionArr.get(unionArr.size()-1)!= arr2[j]){
                    unionArr.add(arr2[j]);
                }
                j++;
            }
        }
        while(i<n){
            if(unionArr.size() ==0|| unionArr.get(unionArr.size()-1)!= arr1[i]){
                unionArr.add(arr1[i]);
            }
            i++;
        }
        while(j<m){
            if(unionArr.size() ==0|| unionArr.get(unionArr.size()-1)!= arr2[j]){
                unionArr.add(arr2[j]);
            }
            j++;
        }
        System.out.print(unionArr);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int arr1[] = new int[n];

        for(int i = 0; i<n; i++){
            arr1[i] = sc.nextInt();
        }
        int m = sc.nextInt();
        int arr2[] = new int[m];
        for(int j =0; j<m; j++){
            arr2[j] = sc.nextInt();
        }

        union(arr1, arr2, n, m);

    }
}
