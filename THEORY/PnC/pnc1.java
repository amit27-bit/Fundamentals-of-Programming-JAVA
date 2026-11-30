import java.util.*;
public class pnc1 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int ans= pnc(n);
        System.out.print(ans);
        scn.close();
    }
    public static int pnc(int n){
        int a= 1;
        for(int i= 1; i<=n; i++){
            a*=i;
        }
        return a;
    }
}
