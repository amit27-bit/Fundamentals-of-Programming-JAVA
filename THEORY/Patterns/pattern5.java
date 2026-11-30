import java.util.*;
public class pattern5 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        for(int i= 1; i<=n; i++){
            for(int space= 1; space<= n-i; space++){
                System.out.print(" ");
            }
            for(int j= 1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        scn.close();
    }
}
