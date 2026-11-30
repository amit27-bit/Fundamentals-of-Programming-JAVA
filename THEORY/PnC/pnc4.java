import java.util.*;
public class pnc4 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int r= scn.nextInt();
        String s= number(n, r);
        System.out.print(s);
        scn.close();
    }
    public static String number(int n, int r){
        int a=1;
        int b=1;
        int c=1;
        for(int i=1; i<=n; i++){
            a*=i;
        }
        for(int j=1; j<=n-r; j++){
            b*=j;
        }
        for(int k=1; k<=r; k++){
            c*=k;
        }
        if((a/(b*c))%2==0){
            return "Even";
        }
        return "Odd";
    }
}
