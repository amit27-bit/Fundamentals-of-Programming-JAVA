import java.util.*;
public class arr6 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int ans= count(arr);
        System.out.print(ans);
        scn.close();
    }
    public static int count(int [] arr){
        int max= Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max= arr[i];
            }
        }
        int maxc=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]!=max){
                maxc++;
            }
        }
        return maxc;
    }
}
