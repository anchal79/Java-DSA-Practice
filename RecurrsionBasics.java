// public class RecurrsionBasics{
//     public static void printdec(int n){
//         if(n==1){
//             System.out.println(n);
//             return;
//         }
//         System.out.print(n+" ");
//         printdec(n-1);
//     }
//     public static void printinc(int n){
//         if(n==1){
//             System.out.print(n+" ");
//             return;
//         }
        
//         printinc(n-1);
//         System.out.print(n+" ");
//     }


//     //factorial
//     public static int fact(int n){
//         if(n==0){
//             return 1;
//         }
//         int fnm1=fact(n-1);
//         int fn=n*fact(n-1);
//         return fn;
//     }


//     //sum of first n natural nos  //tc and sc =O(n)
//     public static int calsum(int n){
//         if(n==1){
//             return 1;
//         }
//         int summ1=calsum(n-1);
//         int calsum=n+calsum(n-1);
//         return calsum; 
//     }


//     //nth fibonacci num   //tc =O(2^n) sc O(n)
//     public static int fib(int n ){
//         if(n==0){
//             return 0;
//         }
//         if(n==1){
//             return 1;
//         }//if(n==0 || n==1){return n ;}
//         int fibm1=fib(n-1);
//         int fibm2=fib(n-2);
//         int fib =fib(n-1)+fib(n-2);//fibm1+fibm2;
//         return fib;
//     }


//     //first occurancein an array
//     public static int firstocc(int arr[], int key, int i){
//         if(i==arr.length){
//             return -1;
//         }
//         if(arr[i]==key){
//             return i;
//         }
//         return firstocc(arr, key, i+1);
//     } //last occ not done
//     //x to the power n
//     public static int power(int x ,int n){
//         if(n==0){
//             return 1;
//         }
//         // int xnm1=power(x, n-1);
//         // int xn=x * xnm1;
//         // return xn;
//         return x * power(x, n-1);
//     }

//     //public static void main(String args[]){
//         //int arr[]={8,3,9,6,5,1,2,5,3};
//         //System.out.println(power(2,3));
//     //}
    
//     //tiling problem
//     public static int tiling(int n){//2xn floor
//         if(n==0 || n==1){
//             return 1;
//         }
//         int fnm1=tiling(n-1);
//         int fnm2=tiling(n-2);

//         int totways=fnm1+fnm2;
//         return totways;
//     }
//     //removing duplicates only seen

//     //frnds pairing problem
//     public static int frndspairing(int n ){
//         if(n==2 || n==1){
//             return n;
//         }
//         return frndspairing(n-1) + (n-1) * frndspairing(n-2);
//     }
//     // binary strings not done 

//     //tower of hanoi
//     public static void toh(int n , char scr, char dest, char help){
//         if(n==1){
//             System.out.println("move disk "+n +" from "+scr +" to "+dest);
//             return;
//         }
//         toh(n-1, scr, help, dest);
//         System.out.println("move disk "+n +" from "+ scr +" to "+ dest);
//         toh(n-1, help, dest, scr);
//     }
//     public static void main(String args[]){
//         //System.out.println(frndspairing(3));
//         int n=3;
//         toh(n,'A','C','B');
//     }                                               

// }

//RELEARN
public class RecurrsionBasics{
    // public static void printNum(int n){
    //     if(n==6){
    //         return;
    //     }
    //     System.out.println(n);
    //     printNum(n+1);
    // }
    // public static void main(String[] args) {
    //     int n=1;
    //     printNum(n);

    // }

    // public static int calSum(int n){

    //     if(n==1){
    //         return 1;
    //     }
    
    //     int sumnm1=calSum(n-1);
    //     return n+sumnm1;


    // }
    // public static void main(String[] args) {
        
    //     int result=calSum(3);
    //     System.out.println(result);
    // }

    // public static int factorial(int n){

    //     if(n==1 || n==0){
    //         return 1;
    //     }
    //     int factnm1= factorial(n-1);
    //     return n*factnm1;
    // }
    // public static void main(String[] args) {
    //     int result=factorial(5);
    //     System.out.println(result);
    // }

    //fib at nth 
    // public static int fib(int n){
    //     if(n==0 || n==1){
    //         return n;
    //     }
    //     return fib(n-1)+fib(n-2);
    // }
    // public static void printfib(int n){
    //     for(int i=0; i<=n; i++){
    //         System.out.print(fib(i)+" ");
    //     }
    //     System.out.println();
    // }
    // public static void main(String[] args) {
    //     int result=fib(3);
    //     System.out.println(result);

    //     System.out.print("Fibonacci series up to n: ");
    //     printfib(3);
    // }


    // public static int calPower(int x, int n){//stack height n
    //     if(n==0){
    //         return 1;
    //     }
    //     if(x==0){
    //         return 0;
    //     }
    //     int xPownm1= calPower(x, n-1);
    //     int xPown= x* xPownm1;
    //     return xPown;
    // }
    // public static void main(String[] args) {
    //     int x=2, n=5;
    //     int ans= calPower(x, n);
    //     System.out.println(ans);
    // }

    public static int calPower(int x, int n){//stack height logn<n
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }
        //n=even
        if(n%2==0){
            return calPower(x, n/2)* calPower(x, n/2);
        }
         //n=odd
        else{
            return calPower(x, n/2)* calPower(x, n/2)*x;
        }

    }
    public static void main(String[] args) {
        int x=2, n=5;
        int ans= calPower(x, n);
        System.out.println(ans);
    }

}
