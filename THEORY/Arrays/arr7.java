import java.util.*;
public class arr7 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int i= scn.nextInt();
        int j= scn.nextInt();
        swap(arr, i, j);
        for(int a=0; a<n; a++){
            System.out.print(arr[a]+" ");
        }
        scn.close();
    }
    public static void swap(int [] arr, int i, int j){
        int temp= arr[i];
        arr[i]= arr[j];
        arr[j]= temp;
    }
}
