


// import java.util.*;
// public class LL {
//     public static void main(String[] args) {
//         LinkedList<String> list=new LinkedList<String>();
//         list.addFirst("a");
//         list.addFirst("is");
//         System.out.println(list);

//         list.addLast("this");
//         System.out.println(list);

//         // list.add is bydefult add.Last

//         for(int i=0; i<list.size(); i++){
//             System.out.print(list.get(i)+" -> ");
//         }
//         System.out.println("null");

//         // list.removeFirst();
//         list.remove(1);
//         System.out.println(list);
//     }
// }



// question 1 
// how to reverse a linked list
//using three pointers

// import com.sun.net.httpserver.Headers;
// import java.util.*;
// public class LL{

//     public void reverseIterate(){
//         if(head==null || head.next==null) return head;
//         Node prevNode=head;
//         Node currNode=head.next;
//         while (currNode!=null) { 
//             Node nextNode=currNode.next; 
//             currNode.next=prevNode;

//             //update
//             prevNode=currNode;
//             currNode=nextNode;
//         }
//         head.next=null;
//         head=prevNode;

//     }
//     public static void main(String[] args) {
//         LinkedList<Integer> list=new LinkedList<>();
//         list.addLast(1);
//         list.addLast(2);
//         list.addLast(3);
//         list.addLast(4);
//         System.out.println(list);

//         list.reverseIterate();
        
//     }
// }

//remove nth node from end of list

// if(head.next==null){
//     return null;
// } 
// int size=0;
// ListNode curr=head;
// while(curr!=null){
//     curr=curr.next;
//     size++;
// }
// if(n==size){
//     return Headers.next;
// }
// int indexToSearch= size-n;
// ListNode prev=head;
// int i=1;
// while(i< indexToSearch){
//     prev=prev.next;// go forward
//     i++;
// }
// prev.next=prev.next.next;
// return head;

// PALIMDROMIC LL

// reverse half the ll and compare
//1-> 2-> 2<-1
//        |
//       null

// middle of ll
//2nd half reverse
// check

// if(head==null || head.next==null) return true;

// ListNode mid=findMid(head);//firsthalf ka end
// ListNode secondHalfStart=reverse(mid.next);



