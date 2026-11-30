import java.util.*;
public class arr10 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        swap(arr);
        for(int k=0; k<n; k++){
            System.out.print(arr[k]+" ");
        }
        scn.close();        
    }
    public static void swap(int [] arr){
        int temp= arr[0];
        arr[0]= arr[arr.length-1];
        arr[arr.length-1]= temp;
    }
}
