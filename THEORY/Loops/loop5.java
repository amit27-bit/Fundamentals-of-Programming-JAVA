import java.util.*;
public class loop5 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int a= 2;
        while(a<=n){
            System.out.print(a+" ");
            a+=2;
        }
        scn.close();
    }
}
