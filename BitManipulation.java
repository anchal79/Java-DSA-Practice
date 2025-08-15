// import java.util.*;
// public class BitManipulation{
//     // public static void oddoreven(int n){
//     //     int bitmask=1;
//     //     if((n&bitmask)==0){  //& with 1 is 0 then the no must be 0 ..and in binary form even no. has 0 at 1s palce 
//     //         //even
//     //         System.out.println("even number");
//     //     } else{
//     //         System.out.println("odd number");
//     //     }
//     // }
//     // public static void main (String args[]){
//     //     oddoreven(3);
//     //     oddoreven(11);
//     //     oddoreven(14); 
//     // }          .................................................

//     // public static int getithbit(int n,int i){
//     //     int bitmask=1<<i;
//     //     if((n&bitmask)==0){
//     //         return 0;
//     //     }else{
//     //         return 1;
//     //     }
//     // }
//     // public static void main (String args[]){
//     //     System.out.println(getithbit(11,3));
//     // } //001011=11
//     //   //
//     // //&=     here at 3 position 1 is there hence 1 return..............................................................


//     // public static int setithbit(int n,int i){
//     //     int bitmask=1<<i;
//     //     return n|bitmask;
//     // }
//     // public static void main(String args[]){
//     //     System.out.println(setithbit(10,2));
//     // }//                                    1  0 1 0 0 0

// }//011000 16+ 32 48


//RELEARN

//bit mask = manipulating bits or numbers
//operations
//get = to get/know the bit
// set= make it 1
// clear =make it 0
// update = make 0 1 and 1 0

import java.util.*;

public class BitManipulation{

    //the pos of bit is started from the right from 0

    //how AND & works = if both are T then only T else F;
    //     //here T=1 and F=0;

    //how | OR works= if both are F then only F else T;
    // i.e if 00 then only 0 

    //how XOR ^ works= if similar values then F 0,
    // different values T 1,

    //binary ones compliment  ~
    //t to f and  f to t 

    //n and pos are given is q.

    // GETBIT

    // public static void main(String[] args) {
    //     int n=5;//0101
    //     int pos=2;
    //     int bitMask=1<<pos;//ie 0001 is << 2=1000

    //     if((bitMask & n)==0){
    //         System.out.println("bit was zero");
    //     }else{
    //         System.out.println("bit was one");
    //     }
    // }

    //SETBIT

    // public static void main(String[] args) {
    //     int n=5;//0101 aftr set bit = 0111 i.e 7
    //     int pos=1;
    //     int bitMask=1<<pos;

    //     int newNumber=bitMask | n;
    //     System.out.println(newNumber);
    // }

    //CLEARBIT

    // public static void main(String[] args) {
    //     int n=5;//0101 
    //     int pos=2;
    //     int bitMask=1<<pos;
    //     int notBitMask=~(bitMask);

    //     int newNumber=notBitMask & n;
    //     System.out.println(newNumber);
    // }

    //UPDATE BIT

  //    set+clear 
  
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int oper=sc.nextInt();
        //oper=1:setoper=0: clear
        int n=5;
        int pos=1;
        int bitMask=1<<pos;
        
        if(oper==1){
            //set
            int newNumber=bitMask | n;
            System.out.println(newNumber);
        }else{
            //clear
            int newBitMask=~(bitMask);
            int newNumber=newBitMask & n;
            System.out.println(newNumber);
        }

    }



    
}
