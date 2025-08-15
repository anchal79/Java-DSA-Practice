// import java.util.*;

// public class Strings{
//     public static void printletters(String str){
//         for(int i=0; i<str.length(); i++){
//             System.out.print(str.charAt(i)+" ");
//         }
//         System.out.println( );
//     }
//     public static void main(String args[]){
//         // char arr[]={'a','b','c','d'};
//         // String str="abcd";
//         // String str2=new String("xyz");
//         // Scanner sc=new Scanner(System.in);
//         // String name;
//         // name=sc.nextLine();
//         // System.out.println(name);
//         // String fullname="anchal jainapure";
//         // System.out.println(fullname.length());

//         //concatenation
//         String firstname="anchal";
//         String lastname="jainapure";
//         String fullname=firstname+" "+lastname;
//         // System.out.println(fullname.charAt(0));
//         printletters(fullname);
//     }
// }                     

//...................................................................

//PALINDROME

// import java.util.*;
// public class Strings{
//     public static boolean ispalimdrome(String str){
//         int n =str.length();
//         for(int i=0; i<str.length()/2; i++){
//             if(str.charAt(i)!=str.charAt(n-i-1)){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main(String args[]){
//         String str="racecar";
//         System.out.println(ispalimdrome(str));
//     }
// }                      .......................................................................
// 


//GET SHORTEST PATH
//import java.util.*;
// public class Strings{
//     public static float getshortestpath(String path){
//         int x=0, y=0;
//         for(int i=0; i<path.length(); i++){
//             char dir=path.charAt(i);
//             //south
//             if (dir=='s'){
//                 y--;
//             }
//             //north
//             else if(dir=='n'){
//                 y++;
//             }
//             //west
//             else if(dir=='w'){
//                 x--;
//             }
//             //east
//             else{
//                 x++;
//             }
//         }
//         int x2=x*x;    //as dist is bet origin and ppoint
//         int y2=y*y;
//         return (float)Math.sqrt(x2+y2);
//     }
//     public static void main(String args[]){
//         String path="ns";
//         System.out.print(getshortestpath(path));
//     }
// }               ....................................................................................................
// 

//STRINGBUILDER
//import java.util.*;
// public class Strings{
//     // public static void main(String args[]){
//     //   StringBuilder sb=new StringBuilder("");
//     //   for (char ch='a'; ch<='z'; ch++){
//     //       sb.append(ch);                   // append yane ek ke bad ek judte jana   
//     //    }                                   //tc =O(26)   but if we didnt use sb then tc=O(26*n^2)
//     //    System.out.println(sb.length());
//     // }
//     public static String compress(String str){
//         String newstr="";
//         for(int i=0; i<str.length(); i++){
//             Integer count=1;
//             while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
//                 count++;
//                 i++;
//             }
//             newstr+=str.charAt(i);
//             if(count>1){
//                 newstr+=count.toString();
//             }
//         }                                            //O(n)=tc
//         return newstr;
//     }
//     public static void main (String args[]) {
//         //StringBuilder sb=new StringBuilder("");
//         //ss 20 june
//         String str="aaabbbcccddd";
//         System.out.println(compress(str));
//     }
// }


// RELEARN
// public class Strings {

//     public static void main(String[] args) {

//         //string declaration
//         // String name="tony";
//         // String sentence="hello im java";
//         // Scanner sc=new Scanner(System.in);   
//         // String name=sc.nextLine();
//         // System.out.println("your name is: "+ name);
//         // //concatenation
//         // String firstname = "anchal";
//         // String lastname = "jainapure";
//         // String fullname = firstname + " " + lastname;
//         // System.out.println(fullname);

//         // //charAt
//         // for (int i = 0; i < fullname.length(); i++) {
//         //     System.out.print(fullname.charAt(i));
//         // }

//         //compare
//         //s1>s2: +ve
//         //s1==s2:0
//         //s1<s2 :-ve 
//         String s1="tony";
//         String s2="tony";
//         // if(s1.compareTo(s2)==0){
//         //     System.out.println("strings are equal");
//         // }else{
//         //     System.out.println("strings ar enot equal");
//         // }

//         if(s1==s2){
//             System.out.println("strings are equal");
//         }else{
//             System.out.println("strings ar enot equal");
//         }
       
        
//         //always use compare to instead of == to compare the strings,
//         // we will learn the reason further  

//         String sentence="tonystark";
//         String name=sentence.substring(4);
//         System.out.println(name);

//         //STRINGS ARE IMMUATABLE 
//     }
// }


//STRINGBUILDERS
import java.util.*;
public class Strings{
    public static void main(String[] args) {
        // StringBuilder sb=new StringBuilder("tony");
        // System.out.println(sb);

        // //char at inex 0
        // System.out.println(sb.charAt(0));

        // //set char at index
        // sb.setCharAt(0,'P');
        // System.out.println(sb);

        // //insert
        // sb.insert(0, 'S');
        // System.out.println(sb);

        // //delete
        // sb.delete(0, 1);
        // System.out.println(sb);
        // sb.delete(3, 4);
        // System.out.println(sb);

        // //append: last me jodna


        //revrse string O(n)tc

    //    StringBuilder sb= new StringBuilder("hello");
    //    for(int i=0; i<sb.length()/2; i++){
    //     int front=i;
    //     int back=sb.length()-1-i;//5-0-1=4

    //     char frontChar=(sb.charAt(front));
    //     char backChar=(sb.charAt(back));

    //     //sb.setCharAt(idx, char;)

    //     sb.setCharAt(front, backChar);
    //     sb.setCharAt(back, frontChar);

    //     System.out.println(sb);


       //}

   


 
    }
}