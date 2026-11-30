import java.util.*;
public class arr3 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        float ans= avg(arr);
        System.out.print(ans);
        scn.close();
    }
    public static int avg(int [] arr){
        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum+= arr[i];
        }
        return sum/arr.length;
    }
}
