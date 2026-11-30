import java.util.*;
public class loop1 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        boolean ans= oddeven(n);
        System.out.print(ans);
        scn.close();
    }
    public static boolean oddeven(int n){
        if(n%2==0){
            return true;
        }
        return false;
    }
}
