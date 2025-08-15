// import java.util.*;
// public class QueueB{

//     public static void main(String args[]){
//         Queue<Integer> q=new ArrayDeque<>(); //ArrayDeque
//         q.add(1);
//         q.add(2);
//         q.add(3);

//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
            
//         }
//     }
// }...........................................................   ss 3/12 2 questions 

// import java.util.*;
// public class QueueB{

//     public static void interleave(Queue<Integer> q){
//         Queue<Integer> firsthalf=new ArrayDeque<>();
//         int size=q.size();

//         for(int i=0; i<size/2; i++){
//             firsthalf.add(q.remove());
//         }

//         while(!firsthalf.isEmpty()){
//             q.add(firsthalf.remove());
//             q.add(q.remove());
//         }
//     }
//     public static void main(String arg[]){
//         Queue<Integer> q=new ArrayDeque<>();
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.add(4);
//         q.add(5);
//         q.add(6);
//         q.add(7);
//         q.add(8);
//         q.add(9);
//         q.add(10);

//         interleave(q);

//         while(!q.isEmpty()){
//             System.out.print(q.remove()+" ");
//         }
//         System.out.println();
//     }
    
// }...............................................................................................

// import java.util.*;
// public class QueueB{

//     public static void reverse(Queue<Integer>q){
//         Stack<Integer>s=new Stack<>();

//         while(!q.isEmpty()){
//             s.push(q.remove());
//         }
//         while(!s.isEmpty()){
//             q.add(s.pop());
//         }
//     }
//     public static void main(String args[]){
//         Queue<Integer>q=new ArrayDeque<>();
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.add(4);
//         q.add(5);

//         reverse(q);

//         while(!q.isEmpty()){
//             System.out.print(q.remove()+" ");
//         }
//         System.out.println();

//     }
// }.....................................................................................

// import java.util.*;
// public class QueueB{
//     public static void main(String args[]){
//         Deque<Integer> deque=new ArrayDeque<>();
//         deque.addFirst(1);
//         deque.addFirst(2);
//         deque.addLast(3);
//         deque.addLast(4);
//         System.out.println(deque);
//         deque.removeLast();
//         System.out.println(deque);

//         System.out.println("first ele is: "+deque.getFirst());
//         System.out.println("last ele is: "+deque.getLast());
//     }
// }........................................................................

// import java.util.*;
// public class QueueB{        //stack using deque
//     static class Stack{
//         Deque<Integer>deque=new ArrayDeque<>();

//         public void push(int data){
//             deque.addLast(data);
//         }
//         public int pop(){
//             return deque.removeLast();
//         }
//         public int peek(){
//             return deque.getLast();
//         }
//     }
//     static class Queue{
//         Deque<Integer>deque=new ArrayDeque<>();

//         public void add(int data){
//             deque.addLast(data);
//         }
//         public int remove(){
//             return deque.removeFirst();
//         }
//         public int peek(){
//             return deque.getFirst();
//         }

//     }
//     public static void main(String args[]){
//         // Stack s=new Stack(); // satck class ka obj banaya hai   // ye jcf wala nahi hai khud se banaya hua jai
//         // s.push(1);
//         // s.push(2);
//         // s.push(3);

//         Queue q=new Queue();
//         q.add(1);
//         q.add(2);
//         q.add(3);

//         System.out.println("peek= "+ q.peek());
//         System.out.println(q.remove());
//         System.out.println(q.remove());
//         System.out.println(q.remove());  //s.
//     }
// }



//RELEARN 
//
// QUEUE USING ARRAY- SUCH QUESTIONS COULD BE ASKED IN INTERV

// public class QueueB{

//     int[] arr;
//     int front, rear, size, capacity;

//     public QueueB(int capacity){
//         this.capacity=capacity;
//         arr=new int[capacity];
//         front=0;
//         rear=-1;
//         size=0;
//     }


//     public boolean isEmpty() {
//         return size == 0;   // no elements
//     }

//     public boolean isFull() {
//         return size == capacity; // max elements reached
//     }

//     public int getSize() {
//         return size;
//     }

//     public void printQueue(){
//         if(isEmpty()){
//             System.out.println("queuue is empty");
//             return;

//         }
//         System.out.println("queue elememts: ");
//         for (int i = 0; i < size; i++) {
//             int index= (front+i)%capacity;
//             System.out.print(arr[index]+ " ");
            
//         }
//         System.out.println();
//     }


//     //enqueue
//     public void enqueue(int data){
//         if(isFull()){
//             System.out.println("queue is full");
//             return;
//         }
//         rear=(rear+1) % capacity;// making the queue circular so that no space is wasted 
//         arr[rear]=data;// insert data at the raer
//         size++;// one more item added
//         System.out.println("Enqueued: " + data);
//     }

//     //dequeue
//     public int dequeue(){
//         if(isEmpty()){
//             System.out.println("Queue is empty");
//             return -1;
//         }
//         int data= arr[front];
//         front=(front+1) % capacity;
//         size--;
//         System.out.println("Dequeued: " + data);
//         return data;
//     }

//     public int peek(){
//         if(isEmpty()){
//             System.out.println("Queue is empty");
//             return -1;
//         }
//         return arr[front];//return item from front without removing
        
//     }
//     public static void main(String[] args) {
//         QueueB q=new QueueB(5);

//         q.enqueue(10);
//         q.enqueue(20);
//         q.enqueue(30);
//         q.enqueue(40);
//         q.enqueue(50);

//         q.printQueue();

//         q.dequeue();
//         q.dequeue();

//         q.printQueue();

//         q.enqueue(60);
//         q.enqueue(70);  // Now it wraps around

//         q.printQueue(); // Output: 30 40 50 60 70

//         System.out.println("Front element: " + q.peek()); // Output: 30
//         System.out.println("Queue size: " + q.getSize()); // Output: 5

//     }

// }

// Queue using linked list
// public class QueueB {
    
//     // Custom Node class for the linked list
//     static class Node {
//         int data;
//         Node next;

//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }

//     // Queue implementation using linked list
//     static class MyQueue {
//         private Node front;
//         private Node rear;
//         private int size;

//         public MyQueue(){
//             front = null;
//             rear = null;
//             size = 0;
//         }

//         // Enqueue - add to the rear
//         public void enqueue(int data) {
//             Node newNode = new Node(data);
//             if (isEmpty()) {
//                 front = rear = newNode;
//             } else {
//                 rear.next = newNode;
//                 rear = newNode;
//             }
//             size++;
//             System.out.println("Enqueued: " + data);
//         }

//         // Dequeue - remove from the front
//         public int dequeue() {
//             if (isEmpty()) {
//                 System.out.println("Queue is empty. Cannot dequeue.");
//                 return -1;
//             }
//             int value = front.data;
//             front = front.next;
//             if (front == null) {
//                 rear = null;
//             }
//             size--;
//             System.out.println("Dequeued: " + value);
//             return value;
//         }

//         // Peek - see the front element
//         public int peek() {
//             if (isEmpty()) {
//                 System.out.println("Queue is empty.");
//                 return -1;
//             }
//             return front.data;
//         }

//         // Check if queue is empty
//         public boolean isEmpty() {
//             return front == null;
//         }

//         // Get the number of elements
//         public int getSize() {
//             return size;
//         }

//         // Print all elements in the queue
//         public void printQueue() {
//             if (isEmpty()) {
//                 System.out.println("Queue is empty.");
//                 return;
//             }
//             Node temp = front;
//             System.out.print("Queue elements: ");
//             while (temp != null) {
//                 System.out.print(temp.data + " ");
//                 temp = temp.next;
//             }
//             System.out.println();
//         }
//     }

//     // Main method to test the queue
//     public static void main(String[] args) {
//         MyQueue queue = new MyQueue();

//         queue.enqueue(10);
//         queue.enqueue(20);
//         queue.enqueue(30);
//         queue.printQueue(); // 10 20 30

//         queue.dequeue(); // Removes 10
//         queue.printQueue(); // 20 30

//         System.out.println("Front: " + queue.peek()); // 20
//         System.out.println("Size: " + queue.getSize()); // 2
//     }
// }


// import java.util.*;
// public class QueueB{
//     public static void main(String[] args) {
       
//         // Queue<Integer> q=new LinkedList<>();

//         Queue<Integer> q=new ArrayDeque<>();


        

//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.add(4);

//         while(!q.isEmpty()){
//             System.out.println(q.peek());
//             q.remove();
//         }

//     }
// }



//questions
// queue using two stacks q. from google, microsoft

import java.util.*;
public class QueueB{

    static class Queue{
        static Stack<Integer> s1= new Stack<>();
        static Stack<Integer> s2= new Stack<>();

        public static boolean isEmpty(){
            return s1.isEmpty();
        }

        public static void add(int data){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            s1.push(data);
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }
        public static int remove(){
            if(isEmpty()){
                System.out.println("empty queue");
                return -1;
            }
            return s1.pop();
        }
        public static int peek(){
            if(isEmpty()){
                System.out.println("empty queue");
                return -1;
            }
            return s1.peek();
        }
    }
    public static void main(String[] args) {
        Queue q=new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);

        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }

    }
}
