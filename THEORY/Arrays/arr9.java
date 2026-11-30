import java.util.*;
public class arr9 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        swap(arr);
        for(int k=0; k<arr.length; k++){
            System.out.print(arr[k]+" ");
        }
        scn.close();
    }
    public static void swap(int [] arr){
        int max= Integer.MIN_VALUE;
        int min= Integer.MAX_VALUE;
        int a=0;
        int b=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max= arr[i];
                a=i;
            }
        }
        for(int j=0; j<arr.length; j++){
            if(arr[j]<min){
                min= arr[j];
                b=j;
            }
        }
        int temp= arr[a];
        arr[a]= arr[b];
        arr[b]= temp;
    }
}
