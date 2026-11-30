import java.util.*;
public class loop11 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        String s= number(n);
        System.out.print(s);
        scn.close();
    }
    public static String number(int n){
        if(n<=1){
            return "Not Prime";
        }
        for(int i= 2; i*i<=n; i++){
            if(n%i==0){
                return "Not Prime";
            }
        }
        return "Prime";
    }
}
