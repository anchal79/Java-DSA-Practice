import java.util.*;
                    
// public class JavaBasics2 {

//     public static void swap(int a,int b){
//         int temp=a;
//         a=b;
//         b=temp;

//         System.out.println("a="+a);
//         System.out.println("b="+b);
//     }


//     public static int factorial(int n){
//         int f=1;

//         for(int i=1;i<=n; i++) {
//             f=f*i;
//         }
//         return f;
//     }

//     public static int binocoe(int n , int r) {
//         int fact_n=factorial(n);
//         int fact_r=factorial(r);
//         int fact_nmr=factorial(n-r);
        
//         int binocoe=fact_n / (fact_r * fact_nmr);
//         return binocoe;
//     }

//     public static void main(String args[]){
        
//         System.out.println(binocoe(2,2));

        
//     }
// }
// next 
// public static boolean isPrime(int n){
//     if (n==2){
//         return true;
//     }
//     for(int i=2; i<=Math.sqrt(n); i++){
//         if(n%i==0){
//             return false;
//         }
//     } return true;
// }
// public static void primesinrange(int n){
//     for(int i=2; i<=n; i++){
//         if (isPrime(i)){
//             System.out.print(i+" ");
//         }
//     }
//     System.out.println();
// }
// public static void main(String args[]){
        
//         primesinrange(100);
// }
// }
// public static void main(String args[]){
//     Scanner sc=new Scanner(System.in);
//     double a=sc.nextDouble();
//     double b=sc.nextDouble();
//     double c=sc.nextDouble();
    
//     double d=(a+b+c)/3;

//     System.out.println(d);
// }
// }
public class JavaBasics2 {
    public static void hollow_rectangle(int totrows, int totcols){

        for(int i=1; i<=totrows; i++){

            for(int j=1; j<=totcols; j++){

                if(i==1 || i==totrows || j==1 || j==totcols){
                    System.out.print("*");
                } else{
                    System.out.print(" ");
                }
            }

        }
        System.out.println();
        
    } 
    public static void main(String args[]){
        hollow_rectangle(4,5);
    }
}