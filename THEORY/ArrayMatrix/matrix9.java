import java.util.*;
public class matrix9 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [][] arr= new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                arr[i][j]= scn.nextInt();
            }
        }
        clockwise(arr);
        scn.close();
    }
    public static void clockwise(int [][] arr){
        for(int i=0; i<arr.length; i++){
            for(int j= arr[0].length-1; j>=0; j--){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
}
