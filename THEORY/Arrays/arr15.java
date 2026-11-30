import java.util.*;
public class arr15 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int x= scn.nextInt();
        int ans= index(arr, x);
        System.out.print(ans);
        scn.close();
    }
    public static int index(int [] arr, int x){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                return i;
            }
        }   
        return -1;
    }
}
