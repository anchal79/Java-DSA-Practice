
// import java.util.*;
// public class Greedy{            //tc O(nlog n)
    
//     public static void main(String args[]){
//         int start[]={1,3,0,5,8,5};
//         int end[]={2,4,6,7,9,9};

//         //sorting
//         int activities[][]=new int [start.length][3];
//         for(int i=0; i<start.length; i++){
//             activities[i][0]=i;
//             activities[i][1]=start[i];
//             activities[i][2]=end[i];
//         }

//         //lambda function -> shortform
//         Arrays.sort(activities, Comparator.comparingDouble(o->o[2]));

//         //end time basis sorted
//         int maxact=0;
//         ArrayList<Integer> ans=new ArrayList<>();

//         //1st acti
//         maxact=1;
//         ans.add(activities[0][0]);
//         int lastend=activities[0][2];

//         for(int i=1; i<end.length; i++){
//             if(activities[i][1]>=lastend){
//                 //activity select
//                 maxact++;
//                 ans.add(activities[i][0]);
//                 lastend=activities[i][2];
//             }
//         }
//         System.out.println("max activities= "+ maxact);
//         for(int i=0; i<ans.size(); i++){
//             System.out.print("A"+ans.get(i)+" ");
//         }
//         System.out.println();

//     }
// } .........................................................................................

// import java.util.*;
// public class Greedy{

//     public static void main(String args[]){
//         int val[]={60,100, 120};
//         int weight[]={10,20,30};
//         int w=50;

//         double ratio[][]=new double[val.length][2];   //double[r][c]
//         //oth col =>idx , 1st col=>ratio

//         for(int i=0; i<val.length; i++){
//             ratio[i][0]=i;
//             ratio[i][1]=val[i]/(double)weight[i];
//         }
//         //ascending order
//         Arrays.sort(ratio, Comparator.comparingDouble( o -> o[1]));

//         int capacity=w;
//         int finalval=0;

//         for(int i=ratio.length-1; i>=0; i--){
//             int idx=(int)ratio[i][0];
//             //include complete value or weight if possible 
//             if(capacity>=weight[idx]){
//                 finalval+=val[idx];
//                 capacity-=weight[idx];
//             }else{
//                 //include fractional item
//                 finalval+=(ratio[i][1]*capacity);
//                 capacity=0;
//                 break;
//             }
//         }
//         System.out.println("final val= "+ finalval);
//     }
// }  // OUTPUT : FIANL VAL = 240  //4/12 ............................................

// MIN ABSOLUTE DIFERENCE PAIRS

// import java.util.*;
// public static class Greddy{          //tc O(nlogn)
//     public static void main(String args[]){
//         int A[]={1,2,3};
//         int B[]={2,1,3};

//         Arrays.sort(A);   //error
//         Arrays.sort(B);

//         int mindif=0;

//         for(int i=0; i<A.length; i++){
//             mindif+=Math.abs(A[i]-B[i]);
//         }
//         System.out.println("min abs diff of pairs= "+ mindif);

//     }
// }//OUTPUT : 0 ...................................................................................


// //MAX CHAIN LENGTH (ACTVITY)
// import java.util.*;
// public class Greedy{

//     public static void main(String args[]){
//         int pairs[][]={{5,24},{39,60},{5,28},{27,40},{50,90}};
        
//         Arrays.sort(pairs, Comparator.comparingDouble(o->o[1]));

//         int chainlen=1;
//         int chainend=pairs[0][1];//last selected pair end // chain end

//         for(int i=1; i<pairs.length; i++){
//             if(pairs[i][0]>chainend){
//                 chainlen++;
//                 chainend=pairs[i][1];
//             }
//         }
//         System.out.println(chainlen);
//     } 
// }.......................................................................

// import java.util.*;

// public class Greedy{
//     public static void main(String args[]){
//         Integer coins[]={1,2,5,10,20,50,100.500,2000};

//         Arrays.sort(coins, Comparator.reverseOrder());// reverse hai isliye Integer use kiya

//         int countofcoins=0;
//         int amt=590;
//         ArrayList<Integer> ans=new ArrayList<>();

//         for(int i=0; i<coins.length; i++){
//             if(coins[i]<=amt){
//                 while(coins[i]<=amt){
//                     countofcoins++;
//                     ans.add(coins[i]);
//                     amt-=coins[i];
//                 }
//             }
//         }
//         System.out.println("total min coins used are: "+ countofcoins);

//         for(int i=0; i<ans.size(); i++){
//             System.out.print(ans.get(i)+" ");
//         }
//         System.out.println();
//     }
// }............................................................................

//CHOCOLATE PROBLEM:

// import java.util.*;

// public class Greedy{

//     public static void main(String args[]){
//         int n=4, m=6;
//         Integer costver[]={2,1,3,1,4};// m-1 cuts
//         Integer costhor[]={4,1,2};//n-1 cuts

//         Arrays.sort(costver, Collections.reverseOrder()); //sorted in descending bcoz we have to cut the expensive
//         Arrays.sort(costhor, Collections.reverseOrder());//expensive cuts first from both the arrays

//         int h=0, v=0; //konsa hor cut and konsa ver cut
//         int hp=1, vp=1;  //count of pieces
//         int cost=0;

//         while(h<costhor.length && v<costver.length){
//             if(costver[v]<=costhor[h]){ //horizontal cuts
//                 cost+=(costhor[h]*vp);
//                 hp++;
//                 h++;
//             }else{  //vertical cuts
//                 cost+=(costver[v]*hp);
//                 vp++;
//                 v++;
//             }
//         }
//         // agar bache hoge toh 
//         while(h<costhor.length){
//             cost+=(costhor[h]*vp);
//             hp++;
//             h++;
//         }
//         while(v<costver.length){
//             cost+=(costver[v]*hp);
//             vp++;
//             v++;
//         }

//         System.out.println("min cost of cuts= "+ cost);

//     }
// }     //OUTPUT : MIN COST OF CUTS: 42
