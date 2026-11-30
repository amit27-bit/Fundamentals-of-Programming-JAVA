import java.util.*;
public class arr5 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int [n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int ans= min(arr);
        System.out.print(ans);
        scn.close();
    }
    public static int min(int [] arr){
        int min= Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]<min){
                min= arr[i];
            }
        }
        return min;
    }
}
