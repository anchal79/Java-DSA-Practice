import java.util.*;

public class ArrayListClassroom{

    public static void main(String args[]){
        ArrayList<Integer>list=new ArrayList<>();
        ArrayList<String>list2=new ArrayList<>();
        ArrayList<Boolean>list3=new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        list2.add("ab");
        list2.add("cd");

        System.out.println(list);
        System.out.println(list2);
        
        //get ele
        int element=list.get(0);
        System.out.println(element);

        //add element in bet
        list.add(1, 9);   //index, element
        System.out.println(list);

        //set element- replace
        list.set(0, 5);
        System.out.println(list);

        //delete ele
        list.remove(3);
        System.out.println(list);

        //size
        int size=list.size();
        System.out.println(size);

        //loops
        for(int i=0; i<list.size(); i++){
            System.out.println(list.get(i));
        }
        System.out.println();

        //sorting
        Collections.sort(list);
        System.out.println(list);
    }

}

