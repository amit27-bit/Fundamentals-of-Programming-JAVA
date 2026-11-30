import java.util.*;
;public class loop9 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        for(int i= 1; i<=n; i++){
            if(n%i==0){
                System.out.print(i+" ");
            }
        }
        scn.close();
    }
}
