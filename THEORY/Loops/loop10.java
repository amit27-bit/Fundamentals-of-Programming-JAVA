import java.util.*;
public class loop10 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int ans= count(n);
        if(ans==0){
            ans= -1;
        }
        System.out.print(ans);
        scn.close();
    }
    public static int count(int n){
        int c= 0;
        for(int i= 1; i<=n; i++){
            if(n%i==0){
                c++;
            }
        }
        return c;
    }
}
