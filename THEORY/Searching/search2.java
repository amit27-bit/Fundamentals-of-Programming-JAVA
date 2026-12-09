import java.util.Scanner;
public class search2 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int k= scn.nextInt();
        int ans= floor(arr, k);
        System.out.print(ans);
        scn.close();
    }
    public static int floor(int [] arr, int k){
        int lo=0; 
        int hi= arr.length-1;
        int ans=-1;
        while(lo<=hi){
            int mid=(lo+hi)/2;
            if(arr[mid]==k){
                return arr[mid];
            }
            else if(arr[mid]>k){
                hi= mid-1;
            }
            else{
                lo= mid+1;
                ans= mid;
            }
        }
        return arr[ans];
    }
}
