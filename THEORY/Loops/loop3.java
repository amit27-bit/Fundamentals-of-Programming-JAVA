import java.util.*;
public class loop3 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        String s= divisible(n);
        System.out.print(s);
        scn.close();
    }
    public static String divisible(int n){
        if(n%2==0 || n%3==0){
            return "yes";
        }
        return "no";
    }
}
