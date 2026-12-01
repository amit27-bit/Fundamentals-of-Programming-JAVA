import java.util.*;
public class list2 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        ArrayList<Integer> list= new ArrayList<>();
        for(int i=0; i<n; i++){
            int val= scn.nextInt();
            list.add(val);
        }
        even(list);
        if(list.isEmpty()){
            System.out.print("EMPTY");
        }
        else{
            System.out.print(list);
        }
        scn.close();
    }
    public static void even(ArrayList<Integer> list){
        for(int i=0; i<list.size(); i++){
            if(list.get(i)%2!=0){
                list.remove(i);
            }
        }
    }
}
