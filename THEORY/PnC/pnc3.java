import java.util.*;
public class pnc3 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int ans= factorial(n);
        System.out.print(ans);
        scn.close();
    }
    public static int factorial(int n){
        int fact= 1;
        int sum= 0;
        for(int i= 1; i<=n; i++){
            fact*=i;
            sum+=fact;
        }
        return sum;
    }
}
