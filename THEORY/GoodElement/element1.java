import java.util.*;
public class element1 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [] arr= new int[n];
        for(int i=0; i<n; i++){
            arr[i]= scn.nextInt();
        }
        int ans= good(arr);
        System.out.print(ans);
        scn.close();
    }
    public static int good(int [] arr){
        int goodcount=0;
        for(int i=0; i<arr.length; i++){
            int tempcount=0;
            for(int j=0; j<arr.length; j++){
                if(arr[j]<arr[i]){
                    tempcount++;
                }
            }
            if(tempcount==arr[i]){
                goodcount++;
            }
        }
        return goodcount;
    }
}
