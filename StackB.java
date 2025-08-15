// //import java.util.ArrayList;
// import java.util.*;

//STACK USING ARRAYLIST
// public class StackB{
//      //static class Stack{
//     //     static ArrayList<Integer>list=new ArrayList<>();
//     //     public static boolean isempty(){
//     //         return list.size()==0;
//     //     }
//     //     //push
//     //     public static void push(int data){
//     //         list.add(data);
//     //     }
//     //     //pop
//     //     public static int pop(){
//     //         if(isempty()){
//     //             return -1;
//     //         }
//     //         int top=list.get(list.size()-1);
//     //         list.remove(list.size()-1);
//     //         return top;
//     //     }
//     //     //peek
//     //     public static int peek(){
//     //         if(isempty()){
//     //             return -1;
//     //         }
//     //         return list.remove(list.size()-1);
//     //     }
//     // }
//     public static void main(String args[]){
//         //Stack s=new Stack();
//         Stack <Integer> s=new Stack<>();      //using jcf
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         s.push(4);

//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }



//PUSH AT BOTTOM
//-RELEARN
/*3
 * 2
 * 1
 * we have to do
 * 3
 * 2
 * 1
 * 4
 * this
 * step1= remove all
 * push4
 * pash all
 * 
 * 
 * empty    4
 * 1        1
 * 2        2
 * 3        3
 * 
 * hence we push 4 1 2 3
 * 3
 * 2
 * 1
 * 4
 */
// import java.util.*;
// public class StackB{
//     public static void pushAtBottom(int data, Stack<Integer>s){

//         if(s.isEmpty()){//push 4
//             s.push(data);
//             return;
//         }

//         int top=s.pop();//stack khali karo= pop all
//         pushAtBottom(data, s);//with the help of recurrsion

//         s.push(top);//push all
//     }
//     public static void main(String[] args) {
//         Stack <Integer> s=new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         pushAtBottom(4, s);

//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }

//     }
// }


// REVERSE STACK
//POP ALL THEN PUSHATBOTTOM ALL
import java.util.*;
public class StackB{
    public static void pushAtBottom(int data, Stack<Integer>s){

        if(s.isEmpty()){
            s.push(data);
            return;
        }

        int top=s.pop();
        pushAtBottom(data, s);

        s.push(top);
    }

    public static void reverse(Stack<Integer>s){
        if(s.isEmpty()){
            return;
        }
        int top=s.pop();
        reverse(s);
        pushAtBottom(top, s);

    }
    public static void main(String[] args) {
        Stack <Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        
        reverse(s);

        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}


//-OLD
// import java.util.*;

// public class StackB{
//     public static void pushatbottom(Stack<Integer> s,int data){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top=s.pop();
//         pushatbottom(s,data);
//         s.push(top);
//     }
//     public static String reverseString(String str){
//         Stack<Character> s=new Stack<>();
//         int idx=0;
//         while(idx<str.length()){
//             s.push(str.charAt(idx));
//             idx++;
//         }
//         StringBuilder result =new StringBuilder("");
//         while(!s.isEmpty()){
//             char curr=s.pop();
//             result.append(curr);
//         }
//         return result.toString();
//     } 
//     public static void main(String args[]){
//         String str="abc";
//         String result=reverseString(str);
//         System.out.println(result);

//     }
     
// }..............................................................................

// import java.util.*;

// public class StackB{
//     public static void pushatbottom(Stack<Integer> s,int data){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top=s.pop();
//         pushatbottom(s,data);  //O(n)
//         s.push(top);
//     }

//     public static void reverseStack(Stack<Integer>s){
//         if(s.isEmpty()){
//             return;
//         }
//         int top=s.pop();
//         reverseStack(s);
//         pushatbottom(s,top);
//     }
//     public static void printStack(Stack<Integer>s){
//         while(!s.isEmpty()){
//             System.out.println(s.pop());
//         }
//     }
//     public static void main(String args[]){
//         Stack<Integer>s=new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);

//         reverseStack(s);
//         printStack(s);

//     }

//     //q .4 ss 2/12/23


//
//}...............................................................................................

// import java.util.*;

// public class StackB{

//     public static void main(String args[]){
//         int arr[]={6,8,0,1,3};
//         Stack<Integer> s=new Stack<>();
//         int nxtgreater[]=new int[arr.length];  //O(n)

//         for(int i=arr.length-1; i>=0; i--){    //for next greater at left puch sakte hai uske liye iteratefrom left
//             //1 while
//             while(!s.isEmpty() && arr[s.peek()]<=arr[i]){   ////agar next smallest pucha toh bas >= kar dena
//                 s.pop();
//             }
//             //2 if else
//             if(s.isEmpty()){
//                 nxtgreater[i]=-1;
//             }else{
//                 nxtgreater[i]=arr[s.peek()];
//             }

//             //3 push in s
//             s.push(i);
//         }
//         for(int i=0; i<nxtgreater.length; i++){
//             System.out.print(nxtgreater[i]+" ");
//         }
//     }
// }...............................................................................

// import java.util.*;
// public class StackB{
//     public static boolean isValid(String str){ //O(n) tc
//         Stack <Character> s=new Stack<>();

//         for(int i=0; i<str.length(); i++){
//             char ch=str.charAt(i);
//             //opening
//             if(ch=='(' || ch=='{' || ch=='['){
//                 s.push(ch);
//             }else{
//                 //closing
//                 if(s.isEmpty()){
//                     return false;
//                 }
//                 if((s.peek()=='(' && ch==')')
//                     ||(s.peek()=='{' && ch=='}')
//                     ||(s.peek()=='[' && ch==']')){
//                         s.pop();
//                 }else{
//                     return false;
//                 }
//             }
//         }
//         if(s.isEmpty()){
//             return true;
//         }else{
//             return false;
//         }
//     }
//     public static void main(String args[]){
//         String str="({})[]]";
//         System.out.println(isValid(str));
//     }
    
// }........................................................................................

// import java.util.*;          //given str is valid
// public class StackB{
//     public static boolean isduplicate(String str){
//         Stack<Character> s=new Stack<>();

//         for(int i=0; i<str.length(); i++){
//             char ch=str.charAt(i);                   //O(n)  more shorter code ss 3/12

//             //closing
//             if(ch==')'){
//                 int count=0;
//                 while(s.peek()!='('){
//                     s.pop();
//                     count++;
//                 }
//                 if(count<1){
//                     return true;  //duplicate
//                 }else{
//                     s.pop();//opening pair
//                 }
//             }else{
//                 //opening
//                 s.push(ch);
//             }
//         }
//         return false;
//     }
//     public static void main(String args[]){
//         String str="((a+b))";
//         String str2="(a+b)";
//         System.out.println(isduplicate(str2));
//     }
// }...............................................................................

// import java.util.*;
// public class StackB{
//     public static void maxarea(int arr[]){             //overall tc O(n)
//         int maxarea=0;
//         int nsr[]=new int[arr.length];
//         int nsl[]=new int[arr.length];

//         //next smaller right            O(n)
//         Stack<Integer> s=new Stack<>();

//         for(int i=arr.length; i>=0; i--){
//             while(!s.isEmpty() && arr[s.peek()]>= arr[i]){
//                 s.pop();
//             }
//             if(s.isEmpty()){
//                 nsr[i]=arr.length;
//             }else{
//                 nsr[i]=s.peek();
//             }
//             s.push(i);
//         }

//         //next smaller left             O(n)
//         s=new Stack<>(); // satck ko khali karna

//         for(int i=0; i<arr.length; i++){
//             while(!s.isEmpty() && arr[s.peek()]>= arr[i]){
//                 s.pop();
//             }
//             if(s.isEmpty()){
//                 nsl[i]=-1;
//             }else{
//                 nsl[i]=s.peek();
//             }
//             s.push(i);
//         }

//         //curr area ;width=j-i-1=nsr[i]-nsl[i]-1     O(n)
//         for(int i=0; i<arr.length; i++){
//             int height=arr[i];
//             int width=nsr[i]-nsl[i]-1;
//             int currarea=height*width;
//             maxarea=Math.max(currarea, maxarea);
//         }
//         System.out.println("max area in histogram= "+ maxarea);
//     }
//     public static void main(String args[]){
//         int arr[]={2,1,5,6,2,3};//heights in histogram
//         maxarea(arr);
//     }
// }