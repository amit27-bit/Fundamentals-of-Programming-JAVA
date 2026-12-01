import java.util.*;
public class list4 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        ArrayList<Integer> list= new ArrayList<>();
        for(int i=0; i<n; i++){
            int val= scn.nextInt();
            list.add(val);
        }
        int x= scn.nextInt();
        indices(list, x);
        scn.close();
    }
    public static void indices(ArrayList<Integer> list, int x){
        ArrayList<Integer> temp= new ArrayList<>();
        for(int i=0; i<list.size(); i++){
            if(list.get(i)==x){
                temp.add(i);
            }
        }
        if(temp.isEmpty()){
            System.out.print("-1");
        }
        else{
            System.out.print(temp);
        }
    }
}
