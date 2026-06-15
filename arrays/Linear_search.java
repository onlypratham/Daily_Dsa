import java.util.*;
public class Linear_search{

    public static void linear_search(int[] numbers,int size, int key){

        for(int i=0; i<size; i++){
            if(numbers[i] == key){
                System.out.print(i);
                return;
            }
            
        }
        System.out.print("couldn't find the key");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int numbers[] = new int[size];
        for(int i=0; i<size; i++){
            numbers[i] =sc.nextInt();
        }
        System.out.print("enter the number you want to find");
        int key = sc.nextInt();

        linear_search(numbers,size, key);
    }
}