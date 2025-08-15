/*
 * hashmap is the key value pair
 * hashmap is a unordered 
 */



// import java.util.*;
// public class Hashmap {
//     public static void main(String[] args) {
//         HashMap<String, Integer> map=new HashMap<>();

//         //insert
//         map.put("India", 120);
//         map.put("US", 40);
//         map.put("China", 150);

//         System.out.println(map);

//         map.put("China", 180);
//         System.out.println(map);

//         //search
//         /*
//          * .get
//          * -key exists-value
//          * -doesnt exists- null
//          * 
//          * .containsKey
//          * -yes-true
//          * -no-false
//          */
//         if(map.containsKey("China")){
//             System.out.println("key is present in the map");
//         }else{
//             System.out.println("key is not present in the map");
//         }

//         System.out.println(map.get("China"));//key exists

//         //iteration type for hashmap
//         /*
//          * normal for loop: for(int i=0; i<n...)
//          * another for loop: for(int val : arr)
//          * hashmap for loop: 
//          * lets compare 2nd and 3rd loop 
//          * int=Map.Entry<String, Integer>
//          * val=e
//          * arr=map.entrySet()
//          */
//         for(Map.Entry<String, Integer> e : map.entrySet()){
//             System.out.println(e.getKey());
//             System.out.println(e.getValue());
//         }

//         map.remove("china");
//     }
// }



//hashmap implementation
/*
 * O(1)
 * put()
 * get()
 * containsKey()
 * remove()
 * size()
 * keySet()
 * 
 * value can be same but key is unique
 * 
 * imp point=
 * hashmap is implemented  in java witth the help of array of linked list
 * normal array is the array if integers
 * 
 * 
 * converting or changing one form of data into another form is called as hashing
 *  n=no. of nodes
 * N=no of buckets
 * L=lambda=n/N= size of the linkedlist
 * L<=k
 * 
 * 
 * L ki vallue jitni kam utna put() optimized
 * agar l jada ho rha ho k se then increase the value of N
 * hence less L less O(L)... this is called Rehashing
 *    
 * hash function
 * it is a kind of black box, 
 * which takes input as a key and gives the output in the form of bucket index
 * 
 */


import java.util.*;
public class Hashmap{
    static class HashMap<K,V>{//k and v are generics and they can have any type of data type 
        private class Node{
            K key;
            V value;

            public Node(K key, V value){
                this.key=key;
                this.value=value;
            }
        }
        private int n;
        private int N;
        private LinkedList<Node> buckets[]; //N=buckets.length
        //buckets naam ka array

        @SuppressWarnings("unchecked")
        public HashMap(){
            this.N=4;
            this.buckets=new LinkedList[4];
            for (int i = 0; i < 4; i++) {
                this.buckets[i]=new LinkedList<>();// har ek bucket pehle null tha, abhi usme khali linkedlist add ki
            }
        }
        private int hashFunction(K key){//bi lie bet 0 ti N-1
           int bi= key.hashCode();
           return Math.abs(bi)%N; //% N bcoz we want the bi to lie in the 0 to N-1
        }
        private int searchInLL(K key, int bi){
            LinkedList<Node> ll=buckets[bi];// iss bucket ke andar yeh wala ll stored hai aur us ll me hum dhunenge key ko
            
            for (int i = 0; i < ll.size(); i++) {
                if(ll.get(i).key==key){
                    //ll.get(i) yeh hume node dega toh node.key....
                    return i;//di
                }
                
            }
            return -1;
        }
        private void rehash(){
            LinkedList<Node> oldBucket[]=buckets; //saare buckets ko oldBucket me store kr liye
            buckets=new LinkedList[N*2]; //update buckets

            for (int i = 0; i < oldBucket.length; i++) {
                LinkedList<Node> ll =oldBucket[i];
                for(int j=0; j<ll.size(); j++){
                    Node node=ll.get(j);
                    put(node.key, node.value);
                }
            }
        }
        public void put(K key, V value){
            int bi= hashFunction(key);
            int di=searchInLL(key, bi);//data index= index of a el in linkedlist

            if(di==-1){// key doesnt exists= no node in ll
                buckets[bi].add(new Node(key, value));
                n++;
            }else{
                //key exists
                Node node=buckets[bi].get(di);
                node.value=value;
            }
            double lambda=(double)n/N;
            if(lambda>2.0){
                //rehashing
                rehash();
            }
        }
        public V get(K key){
           int bi= hashFunction(key);
            int di=searchInLL(key, bi);//data index= index of a el in linkedlist

            if(di==-1){// key doesnt exists= no node in ll
                return null;
            }else{
                //key exists
                Node node=buckets[bi].get(di);
                return node.value;
            }
        }
        public boolean containsKey(K key){
            int bi= hashFunction(key);
            int di=searchInLL(key, bi);//data index= index of a el in linkedlist

            if(di==-1){// key doesnt exists= no node in ll
                return false;
            }else{
                //key exists
                return true;
            }
        }
        public V remove(K key){
            int bi= hashFunction(key);
            int di=searchInLL(key, bi);//data index= index of a el in linkedlist

            if(di==-1){// key doesnt exists= no node in ll
                return null;
            }else{
                //key exists
                Node node=buckets[bi].remove(di);
                n--;
                return node.value;
            }
        }
        public ArrayList<K> keySet(){
            ArrayList<K> keys= new ArrayList<>();
            for(int i=0; i<buckets.length; i++){//bi
                LinkedList<Node> ll=buckets[i];
                for(int j=0; j<ll.size(); j++){
                    Node node= ll.get(j);
                    keys.add(node.key);

                }
            }
            return keys;

        }
        public boolean isEmpty(){
            return n==0;
        }

    }
    public static void main(String[] args) {
        HashMap<String, Integer> map=new HashMap<>();
        map.put("India",190);
        map.put("China",200);
        map.put("US",50);

        ArrayList<String> keys= map.keySet();
        for(int i=0; i<keys.size(); i++){
            System.out.println(keys.get(i)+" "+map.get(keys.get(i)));
        }
        
    }
}