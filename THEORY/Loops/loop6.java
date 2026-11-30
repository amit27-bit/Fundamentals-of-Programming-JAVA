import java.util.*;
public class loop6 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        int a= 4;
        while(a<=n){
            System.out.print(a+" ");
            a+=4;
        }
        scn.close();
    }
}
