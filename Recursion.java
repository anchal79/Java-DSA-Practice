
import java.util.*;


public class Recursion{
    //tower of hanoi
    //tc= O(2^n-1)==O(2^n)
    // public static void towerOfHanoi(int n, String src, String helper, String dest){
    //     if(n==1){
    //         System.out.println("transfer disk "+n +"from"+src+" to "+dest);
    //         return;
    //     }
    //     towerOfHanoi(n-1, src, dest, helper);// helper==dest
    //     System.out.println("transfer disk "+n +"from"+src+" to "+dest);
    //     towerOfHanoi(n-1, helper, src, dest);
    // }
    // public static void main(String[] args) {
    //     int n=3;
    //     towerOfHanoi(n, "S", "H", "D");
    // }

    // //reverse string 
    // //tc= string length=O(n)
    // public static void printRev(String str, int idx){
    //     if(idx==0){
    //         System.out.println(str.charAt(idx));
    //         return;
    //     }
    //     System.out.print(str.charAt(idx));
    //     printRev(str, idx-1);
    // }
    // public static void main(String[] args) {
    //     String str="abcd";
    //     printRev(str, str.length()-1);
    // }

    // //1st and last occureance of the elementt
    // //index OR initialise jisse kiya tha woh
    // //so first and last =-1
    
    // public static int first=-1;
    // public static int last=-1;

    // public static void findOccur(String str, int idx, char element){
    //     if(idx==str.length()){
    //         System.out.println(first);
    //         System.out.println(last);
    //         return;
    //     }
    //     char currChar=str.charAt(idx);
    //     if(currChar==element){
    //         if(first==-1){
    //             first=idx;
    //         }else{
    //             last=idx;
    //         }
    //     }
    //     findOccur(str, idx+1, element);
    // }
    // public static void main(String[] args) {
    //     String str="abaacdaefaa";
    //     findOccur(str, 0, 'a');
    // }


    // //sorted array
    // //tc= arr length=O(n)
    // public static boolean isSorted(int arr[], int idx){
    //     if(idx==arr.length-1){
    //         return true;
    //     }
    //     if(arr[idx]>=arr[idx+1]){//unsorted
    //         return false;
    //     }
    //     return isSorted(arr, idx+1);
    // }
    // public static void main(String[] args) {
    //     int arr[]={1, 3, 6 , 3};
    //     System.out.println(isSorted(arr, 0));
    // }

    // //move all x to end 
    // //tc= length of string + count =n+n=2n=n= O(n)
    // public static void moveAllx(String str, int idx, int count, String newString ){
    //     if(idx==str.length()){
    //         for(int i=0; i<count; i++){
    //             newString+="x";
    //         }
    //         System.out.println(newString);
    //         return;
    //     }
    //     char currChar=str.charAt(idx);
    //     if(currChar=='x'){
    //         count++;
    //         moveAllx(str, idx+1, count, newString);
    //     }else{
    //         newString+=currChar;
    //         moveAllx(str, idx+1, count, newString);
    //     }
    // }
    // public static void main(String[] args) {
    //     String str="axxxbxcdexxfg";
    //     moveAllx(str, 0, 0, "");
    // }


    // //remove duplicate
    // public static boolean[] map= new boolean[26]; 
    // public static void removeDup(String str, int idx, String newString){
    //     if(idx==str.length()){
    //         System.out.println(newString);
    //     }
    //     char currChar=str.charAt(idx);
    //     if(map[currChar-'a']){
    //         removeDup(str, idx+1, newString);
    //     }else{
    //         newString+=currChar;
    //         map[currChar-'a']=true;
    //         removeDup(str, idx+1, newString);
    //     }
    // }
    // public static void main(String[] args) {
    //     String str="aabbdcc";
    //     removeDup(str, 0, "");
    // }


    // //subsequences of string
    // //leetcode-longest substring 
    // //tc= O(2^n)
    // public static void subseq(String str, int idx, String newString){
    //     if(idx==str.length()){
    //         System.out.println(newString);
    //         return;
    //     }
    //     char currChar=str.charAt(idx);

    //     //to be
    //     subseq(str, idx+1, newString+currChar);

    //     //or not to be
    //     subseq(str, idx+1, newString); 
    // }
    // public static void main(String[] args) {
    //     String str="abc";
    //     subseq(str, 0, "");
    // }


    // //unique subset
    // //using hashset
    // public static void subseq(String str, int idx, String newString, HashSet<String> set){
    //     if (idx == str.length()) {
    //         if (!set.contains(newString)) {
    //             System.out.println(newString);
    //             set.add(newString);
    //         }
    //         return;
    //     }
    //     char currChar=str.charAt(idx);

    //     //to be
    //     subseq(str, idx+1, newString+currChar, set);

    //     //or not to be
    //     subseq(str, idx+1, newString, set); 
    // }
    // public static void main(String[] args) {
    //     String str="aaa";
    //     HashSet<String> set=new HashSet<>();
    //     subseq(str, 0, "", set);
    // }


    



}