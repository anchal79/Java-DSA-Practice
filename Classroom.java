import java.util.ArrayList;

public class Classroom{

//     public static void main(String args[]){
//         ArrayList<Integer>list=new ArrayList<>();
//         ArrayList<String>list2=new ArrayList<>();
//         ArrayList<Boolean>list3=new ArrayList<>();

//         list.add(6);
//         list.add(9);
//         list.add(8);
//         list.add(7);

//         System.out.println(list);

//         // get operation
//         int element= list.get(2);
//         System.out.println(element);

//         //delete
//         list.remove(2);
//         System.out.println(list);

//         //set
//         list.set(2,10);
//         System.out.println(list);

//         //contains
//         System.out.println(list.contains(10));
//         System.out.println(list.contains(5));

//         

//     }

public static int storewater(ArrayList<Integer>height){
    int maxwater=0;
    //brute force
    for(int i=0; i<height.size(); i++){
        for(int j=i+1; j<height.size(); j++){
            int ht=Math.min(height.get(i), height.get(j));
            int width=j-i;
            int currwater=ht*width;
            maxwater=Math.max(maxwater, currwater);
        }
    }
    return maxwater;
}

public static void main(String args[]){
    ArrayList<Integer>height=new ArrayList<>();

    height.add(1);
    height.add(8);
    height.add(6);
    height.add(2);
    height.add(5);
    height.add(4);
    height.add(8);
    height.add(3);
    height.add(7);

    System.out.println(storewater(height));    

}






}

