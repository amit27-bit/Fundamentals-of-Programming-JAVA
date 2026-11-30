import java.util.*;
public class arr11 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int k=0; k<n; k++){
            arr[k]= scn.nextInt();
        }
        int i= scn.nextInt();
        int j= scn.nextInt();
        reverse(arr, i, j);
        for(int l=0; l<n; l++){
            System.out.print(arr[l]+" ");
        } 
        scn.close();
    }
    public static void reverse(int [] arr, int i, int j){
        while(i<j){
            int temp= arr[i];
            arr[i]= arr[j];
            arr[j]= temp;
            i++;
            j--;
        }
    }
}
