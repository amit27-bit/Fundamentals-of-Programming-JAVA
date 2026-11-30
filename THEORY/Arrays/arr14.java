import java.util.*;
public class arr14 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int x= scn.nextInt();
        int ans= frequency(arr, x);
        System.out.print(ans);
        scn.close();
    }
    public static int frequency(int [] arr, int x){
        int count= 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                count++;
            }
        }
        return count;
    }
}
