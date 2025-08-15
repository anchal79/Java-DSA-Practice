
// import java.util.*;

// public class practice {
//     public static void main(String args[]){

//         // Scanner sc=new Scanner(System.in);

//         // System.out.println("input num1:");
//         // int num1=sc.nextInt();

//         // System.out.println("input num2:");
//         // int num2=sc.nextInt();

//         // System.out.println("ans is: "+ num1*num2);........................

//         // Scanner sc=new Scanner(System.in);

//         // System.out.println("enter num: ");
//         // int num= sc.nextInt();

//         // for(int i=1; i<=10; i++){
//         //     System.out.println( num +"x"+i+"="+num*i);
//         // }

//         // System.out.println(25.5-13.7);..........................

//         // Scanner sc=new Scanner(System.in);

//         // System.out.println("enter radius: ");
//         // double r=sc.nextDouble();

//         // System.out.println("perimeter is: "+ 2*3.14*r);
//         // System.out.println("area is: "+ 3.14*r*r);...............................

//         Scanner sc=new Scanner(System.in);

//         System.out.println("enter num1: ");
//         float a=sc.nextFloat();

//         System.out.println("enter num2: ");
//         float b=sc.nextFloat();

//         System.out.println("enter num3: ");
//         float c=sc.nextFloat();

//         System.out.println("average: "+ (a+b+c)/3);



//     }
// }

import java.util.*;

public class practice{

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        for(int i=0; i<=n; i++){
            sum=sum+i;
        }
        System.out.println(sum);
    }
   
}