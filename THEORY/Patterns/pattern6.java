import java.util.*;
public class pattern6 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        for(int i= 1; i<=n; i++){
            for(int space= 1; space<= i-1; space++){
                System.out.print(" ");
            }
            for(int j= 1; j<= n-i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        scn.close();
    }
}
