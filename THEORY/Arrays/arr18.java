import java.util.*;
public class arr18 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int ans= maxdiff(arr);
        System.out.print(ans);
        scn.close();
    }
    public static int maxdiff(int [] arr){
        int max= Integer.MIN_VALUE;
        int min= Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]+i>max){
                max= arr[i]+i;
            }
        }
        for(int j=0; j<arr.length; j++){
            if(arr[j]+j<min){
                min= arr[j]+j;
            }
        }
        return max-min;
    }
}
