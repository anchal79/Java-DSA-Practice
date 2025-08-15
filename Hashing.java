/*
 * used for better tc
 * very very imppppp data structure
 * 
 * insert , delete, search all O(1)
 */

import java.util.*;
public class Hashing {
    public static void main(String[] args) {
        //creating
        HashSet<Integer> set=new HashSet<>();
        //insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);//list.add(el)
        //search
        if(set.contains(1)){
            System.out.println("set contains 1 "+"and size is "+set.size());
        }else{
            System.out.println("does not contain");
        }

        //print all elememts
        System.out.println(set);

        //delete
        set.remove(1);
        System.out.println("deleted");

        //iterator
        Iterator it=set.iterator();
        //iterator ke 2 functions
        // hasnext and next

        /* 
            next()=>
         * pehele se it iterator points to a null val (visualize)
         * when we write it.next then it points to any of the el in set first time
         * hasNext()->
         * returns true or false
        */

        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
    
}
