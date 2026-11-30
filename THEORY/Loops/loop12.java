import java.util.*;
public class loop12 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        if(isPrime(n)){
            System.out.print("Prime");
        }
        else{
            System.out.print("Not Prime");
        }
        scn.close();
    }
    public static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i= 2; i*i<=n; i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
