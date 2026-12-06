import java.util.*;
public class matrix8 {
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
        transpose(arr);
        scn.close();
    }
    public static void transpose(int [][] arr){
        int [][] temp= new int[arr[0].length][arr.length];
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[0].length; j++){
                temp[j][i]= arr[i][j];
            }
        }
        for(int i=0; i<arr[0].length; i++){
            for(int j=0; j<arr.length; j++){
                System.out.print(temp[i][j]+" ");
            }
            System.out.println();
        }
    }
}
