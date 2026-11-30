import java.util.*;
public class arr13 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int k= scn.nextInt();
        k%= n;
        rotate(arr, k);
        for(int j=0; j<n; j++){
            System.out.print(arr[j]+" ");
        }
        scn.close();
    }
    public static void rotate(int [] arr, int k){
        int [] temp= new int[arr.length];
        for(int i=0; i<arr.length; i++){
            temp[(i+k)%arr.length]= arr[i];
        }
        for(int j=0; j<arr.length; j++){
            arr[j]= temp[j];
        }
    }
}
