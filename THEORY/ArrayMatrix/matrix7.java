import java.util.*;
public class matrix7 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int [][] arr= new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                arr[i][j]= scn.nextInt();
            }
        }
        transpose(arr);
        scn.close();
    }
    public static void transpose(int [][] arr){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                System.out.print(arr[j][i]+" ");
            }
            System.out.println();
        }
    }
}
