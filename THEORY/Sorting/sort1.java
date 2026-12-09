import java.util.*;
public class sort1 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        ascending(arr);
        scn.close();
    }
    public static void ascending(int [] arr){
        for(int i=1; i<arr.length; i++){
            boolean flag= true;
            for(int j=0; j<arr.length-i; j++){
                if(arr[j]>arr[j+1]){
                    flag= false;
                    int temp= arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp;
                }
            }
        }
        for(int k=0; k<arr.length; k++){
            System.out.print(arr[k]+" ");
        }
    }
}
