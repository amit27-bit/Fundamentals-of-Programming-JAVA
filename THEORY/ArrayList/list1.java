import java.util.*;
public class list1 {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int n= scn.nextInt();
        ArrayList<Integer> list= new ArrayList<>();
        for(int i=0; i<n; i++){
            int val= scn.nextInt();
            list.add(val);
        }
        int i= scn.nextInt();
        int j= scn.nextInt();
        swap(list, i, j);
        System.out.print(list);
        scn.close();
    }
    public static void swap(ArrayList<Integer> list, int i, int j){
        int temp1= list.get(i);
        int temp2= list.get(j);
        list.set(i, temp2);
        list.set(j, temp1);
    }
}
