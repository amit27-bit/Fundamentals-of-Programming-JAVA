import java.util.*;
public class search1 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int k= scn.nextInt();
        boolean ans= search(arr, k);
        System.out.print(ans);
        scn.close();
    }
    public static boolean search(int [] arr, int k){
        int lo=0;
        int hi=arr.length-1;
        while(lo<=hi){
            int mid= (lo+hi)/2;
            if(arr[mid]==k){
                return true;
            }
            else if(arr[mid]>k){
                hi= mid-1;
            }
            else{
                lo= mid+1;
            }
        }
        return false;
    }
}
