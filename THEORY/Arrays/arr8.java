import java.util.*;
public class arr8 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        reverse(arr);
        scn.close();
    }
    public static void reverse(int [] arr){
        for(int i=arr.length-1; i>=0; i--){
            System.out.print(arr[i]+" ");
        }
    }
}
