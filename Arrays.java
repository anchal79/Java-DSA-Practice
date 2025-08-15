import java.util.*;

    //  public static void main(String args[]){

        // int marks[]=new int[100];

        // Scanner sc=new Scanner(System.in);
        // //int phy;
        // //phy=sc.nextInt();
        // marks[0]=sc.nextInt();  //phy
        // marks[1]=sc.nextInt();  //chem
        // marks[2]=sc.nextInt(); //maths

        // System.out.println("phy:"+marks[0]);
        // System.out.println("chem:"+marks[1]);
        // System.out.println("maths:"+marks[2]);       1st complete


        // int marks[]={97,98,99};
        // update(marks);

        // for(int i=0; i<marks.length; i++);{
        //     System.out.print(marks[i]+" ");
        // }
        // System.out.println();
    // }
//     public static int linearsearch(int nums[],int key){..........3
//         for(int i=0; i<nums.length; i++){
//             if(nums[i]==key){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     public static void main(String args[]){
//         int nums[]={2,4,6,8,10,12,14};
//         int key=80;
        
//         int index=linearsearch(nums,key);
//         if(index==-1){
//             System.out.println("not found");
//         } else{
//             System.out.println("key is at index:"+index);
//         }
//     }                                                               ...............3
// public static int getlargest(int nums[]){                                 ........4    
//     int largest=Integer.MIN_VALUE;
//     int smallest=Integer.MAX_VALUE;

//     for(int i=0; i<nums.length; i++){
//         if(largest<nums[i]){
//             largest=nums[i];
//         }
//         if(smallest>nums[i]){
//             smallest=nums[i];
//         }
//     }
//     System.out.println("smallest is:"+smallest);
//     return largest;
// }
// public static void main(String args[]){
//     int nums[]={1,2,3,4,5};
//     System.out.println("largest vaiue is:"+getlargest(nums));
// }                                                         ...........................4

// public static int binarysearch(int nums[],int key){           ........5
//     int start=0, end=nums.length-1;

//     while(start<=end){
//         int mid=(start+end)/2;

//         if(nums[mid]==key){
//             return mid;
//         }
//         if(nums[mid]<key){
//             start=mid+1;
//         }else{
//             end=mid-1;
//         }
//     }
//     return -1;
// }

// public static void main(String args[]){
//     int nums[]={2,4,6,8,10,12};
//     int key=2;

//     System.out.println("index for key is :"+binarysearch(nums,key));
// }                                                                           ...........5
// public static void reverse(int nums[]){           ............6
//     int first=0, last=nums.length-1;

//     while(first<last){
//         int temp=nums[last];
//         nums[last]=nums[first];
//         nums[first]=temp;

//         first++;
//         last--;
//     }
// }
// public static void main(String args[]){
//     int nums[]={2,4,6,8,10,12};

//     reverse(nums);
//     for (int i=0; i<nums.length; i++){
//         System.out.print(nums [i]+" ");
//     }
//     System.out.println();
// }                                                   ...............................6


// public static void printpairs(int nums[]){          ........................7
//     int tp=0;     
//     for(int i=0; i<nums.length; i++){
//         int curr=nums[i];
//         for(int j=i+1; j<nums.length; j++){
//             System.out.print("("+ curr+","+nums[j]+")");
//             tp++;
//         }
//         System.out.println();
        
//     }
//     System.out.println(tp);
// }
// public static void main(String args[]){
//     int nums[]={2,4,6,8,10};
//     printpairs(nums);
// }                                                                                       ...............7
// public class Arrays {

//     public static void maxsubarraysum(int nums[]){
//         int currsum=0;
//         int maxsum=Integer.MIN_VALUE;
//         int prefix[]=new int [nums.length];
//         prefix[0]=nums[0];
//         for (int i=1; i<prefix.length; i++){
//             prefix[i]=prefix[i-1]+nums[i];
//         }
//         for(int i=0; i<nums.length; i++){
//             int start=i;
//             for(int j=i; j<nums.length; j++){
//                 int end=j;

//                 currsum=start==0? prefix[end]:prefix[end]-prefix[start-1];
//                 // for(int k=start; k<=end; k++){
//                 //     // System.out.print(nums[k]+" ");
//                 //     currsum+=nums[k];
//                 // }   
//                 // System.out.println(currsum);
//                 if(maxsum<currsum){
//                     maxsum=currsum;
//                 }
//             }
//         }
//         System.out.println("max sum="+maxsum);
//     }
//     public static void main(String args[]){
//         int nums[]={2,4,6,8,10};
//         maxsubarraysum(nums);
//     }
 //}                                                       ...........8
// public class Arrays{
//     public static int stocks(int prices[]){
//         int buyprice=Integer.MAX_VALUE;
//         int maxprofit=0;

//         for(int i=0; i<prices.length; i++){
//             if (buyprice<prices[i]){
//                 int profit=prices[i]-buyprice;
//                 maxprofit=Math.max(maxprofit,profit);
//             }else{
//                 buyprice=prices[i];
//             }
//         }
//         return maxprofit;
//     }
//     public static void main(String args[]){
//         int prices[]={7,1,5,3,6,4};
//         System.out.println(stocks(prices));
//     }
// }


//RELEARN
public class Arrays{
    // public static void main(String[] args) {
    //     int marks[]=new int [3];
    //     marks[0]=97;
    //     marks[1]=67;
    //     marks[2]=87;
    //     // System.out.println(marks[0]);
    //     // System.out.println(marks[1]);
    //     // System.out.println(marks[2]);
    //     for(int i=0; i<3; i++){
    //         System.out.println(marks[i]);
    //     }


    // }
   // public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // int size=sc.nextInt();
        // String names[]=new String[size];

        // for(int i=0; i<size; i++){
        //     names[i]=sc.nextLine();
        // }
        // for(int i=0; i<names.length; i++){
        //     System.out.println(names[i]);
        // }
    //}

    // public static int getlargest(int nums[]){                                    
    //     int largest=Integer.MIN_VALUE;
    //     int smallest=Integer.MAX_VALUE;

    //     for(int i=0; i<nums.length; i++){
    //         if(largest<nums[i]){
    //             largest=nums[i];
    //          }
    //         if(smallest>nums[i]){
    //           smallest=nums[i];
    //         }
    //     }
    //     System.out.println("smallest is:"+smallest);
    //     return largest;
    // }
    // public static void main(String args[]){
    //     int nums[]={1,2,3,4,5};
    //     System.out.println("largest vaiue is:"+getlargest(nums));
    // }  

    // public static int order(int num[], int size){
    //     for(int i=0; i<nums.length; i++){
    //         if((i+1)<i){
    //             System.out.println("not anascending order");
    //         }else{
    //             System.out.println("ascending order");
    //         }
    //     }
    //     return nums;
    // }
    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);

    //     int size=sc.nextInt();   
    //     int nums[]=new nums[size];

    //     for(int i=0; i<nums.length; i++){
    //         nums[i]=sc.nextInt();
    //     }
    //     order();
        
    // }

   



    public static int[] order(int num[], int size) {
        boolean ascending = true;

        for (int i = 0; i < size - 1; i++) {
            if (num[i] > num[i + 1]) {
                ascending = false;
                break;
            }
        }

        if (ascending) {
            System.out.println("Ascending order");
        } else {
            System.out.println("Not in ascending order");
        }

        return num;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int nums[] = new int[size];  // Correct array initialization

        System.out.println("Enter array elements:");
        for (int i = 0; i < size; i++) {
            nums[i] = sc.nextInt();
        }

        // Call the order method with the correct parameters
        nums = order(nums, size);

        System.out.println("Array elements:");
        for (int num : nums) {
            System.out.print(num + " ");
        }

        sc.close();
    }



    
}
