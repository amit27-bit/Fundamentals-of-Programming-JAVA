import java.util.*;
public class matrix5 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int m= scn.nextInt();
        int [][] arr= new int[n][m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                arr[i][j]= scn.nextInt();
            }
        }
        print(arr);
        scn.close();
    }
    public static void print(int [][] arr){
        for(int i=0; i<arr[0].length; i++){
            for(int j= arr.length-1; j>=0; j--){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
}
