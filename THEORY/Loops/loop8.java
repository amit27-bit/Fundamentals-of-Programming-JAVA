import java.util.*;
public class loop8 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int ans= reverse(n);
        System.out.print(ans);
        scn.close();
    }
    public static int reverse(int n){
        int rev= 0;
        while(n!=0){
            int rem= n%10;
            rev= rev*10 + rem;
            n/=10;
        }
        return rev;
    }
}
