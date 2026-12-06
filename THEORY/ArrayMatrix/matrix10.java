import java.util.*;
public class matrix10 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [][] arr= new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                arr[i][j]= scn.nextInt();
            }
        }
        anticlockwise(arr);
        scn.close();
    }
    public static void anticlockwise(int [][] arr){
        for(int i= arr[0].length-1; i>=0; i--){
            for(int j= 0; j<arr.length; j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
}
