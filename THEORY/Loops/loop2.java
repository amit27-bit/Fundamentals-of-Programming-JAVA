import java.util.*;
public class loop2 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int a= scn.nextInt();
        int b= scn.nextInt();
        int ans= max(a, b);
        System.out.print(ans);
        scn.close();
    }
    public static int max(int a, int b){
        if(a>b){
            return a;
        }
        return b;
    }
}
