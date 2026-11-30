import java.util.*;
public class loop4 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        String s= grading(n);
        System.out.print(s);
        scn.close();
    }
    public static String grading(int n){
        if(n>90){
            return "excellent";
        }
        else if(n<=90 && n>80){
            return "good";
        }
        else if(n<=80 && n>70){
            return "average";
        }
        else if(n<=70 && n>60){
            return "below average";
        }
        else{
            return "fail";
        }
    }
}
