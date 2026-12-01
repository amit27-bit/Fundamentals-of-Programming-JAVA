import java.util.*;
public class list3 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        ArrayList<Integer> list= new ArrayList<>();
        for(int i=0; i<n; i++){
            int val= scn.nextInt();
            list.add(val);
        }
        int x= scn.nextInt();
        remove(list, x);
        if(list.isEmpty()){
            System.out.print("EMPTY");
        }
        else{
            System.out.print(list);
        }
        scn.close();
    }
    public static void remove(ArrayList<Integer> list, int x){
        for(int i=0; i<list.size(); i++){
            if(list.get(i)==x){
                list.remove(i);
            }
        }
    }
}
