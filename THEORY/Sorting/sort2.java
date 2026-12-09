import java.util.*;
public class sort2 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int ans= removal(arr);
        System.out.print(ans);
        scn.close();
    }
    public static int removal(int [] arr){
        Arrays.sort(arr);
        int ans=0;
        for(int i=0; i<arr.length; i++){
            int element= arr[i];
            int contribution= arr.length-i;
            ans= element*contribution+ans;
        }
        return ans;
    }
}
