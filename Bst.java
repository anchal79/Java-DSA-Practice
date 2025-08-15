/*
 * in normal bioinary tree the tc to search node is O(n)
 * where n is no. of nodes
 * in bst tc is O(h) or O(log n)
 * where h is height
 * used for fast lookup
 * 
 * inorder traversals in bst are sorted seq
 * left root right
 * 
 * binary search= mid wala
 * 
 * strategy: most problems will be solved using recurrsion
 * i.e by dividing into subproblems and making recurrsive calls
 * 
 * 
 * tc of search and insert is same O(h)
 * 
 * skewed bst means kisi ek taraf jhuka hua
 * skewed bst tc=O(h)=O(n)  bcoz h=n
 * 
 * AVL is a balanced bst  h=log n
 * 
 * tc of trie is better than these two
 */
import java.util.*;
public class Bst {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int val){
            this.data=val;
        }
    }
    // return type node qki recurrsively insert karenge values
    public static Node insert(Node root, int val){
        if(root==null){
            root=new Node(val);
            return root;
        }
        if(root.data>val){
            //left sub
            //insert(root.left, val);
            root.left=insert(root.left, val);
        }else{
            root.right=insert(root.right, val);
        }
        return root;
    }
    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);

    }
    public static boolean search(Node root, int key){
        if(root==null){
            return false;
        }
        if(root.data>key){
            return search(root.left, key);
        }else if (root.data==key) {
            return true;
        }else{
            return search(root.right, key);
        }
    }
    //imp question 
    //delete a node in bst
    //adobe

    //delete a node
    /*
     * 3 cases :
     */

    // inorder successor in bst is leftmost in right subtree
    // chota wala in the right most 

    public static Node delete(Node root, int val){
        if(root.data>val){
            //delete(root.left, val); // leftsubtree mese delte hogi value
            //jo bhi return hoga usko store karenge root.left me
            root.left=delete(root.left, val);
        }else if(root.data<val){
            root.right=delete(root.right, val);
        }else{
            //root.data==val
            //case1
            if(root.left==null && root.right==null){
                return null;
            }
            //case2
            if(root.left==null){
                return root.right;
            }else if(root.right==null){
                return root.left;
            }
            //case 3
            /*
             * find inorder successor ie. leftmost in tyhe irghtsubtree
             *      1
             *     / \
             *    2   3
             *       / \
             *      4   5
             * INORDER 21435
             * so 
             * if delete 3
             * then
             * replace 3 with IS i.e 5
             * and then delete 5
             */

             //case3 
            Node IS=inorderSuccessor(root.right);
            root.data=IS.data; //replace
            root.right=delete(root.right, IS.data); // delete IS in right tree

        }
        return root;
    }
    public static Node inorderSuccessor(Node root){
        while(root.left!=null){
            root=root.left;
        }
        return root;
    }


    //question
    //prinr in range 
    //x=6; y=10

    public static void printInRange(Node root, int x, int y){
        if(root==null){
            return;
        }
        //agar root ki val x aur y ke bich me lie karti hai 
       // mtlb val leftsubtree me bhi hai aur right me bhi 
        if(root.data>=x && root.data<=y){
            printInRange(root.left, x, y); //look left, print
            System.out.print(root.data+" ");//look root, print
            printInRange(root.right, x, y); //look right, print
        }else if(root.data>=y){
            //mtlb sab left side me hai
            printInRange(root.left, x, y);
        }else{
            //sab right me hai
            printInRange(root.right, x, y);
        }
    }

    //question2 
    //root to leaf paths
    //using arraylist and backtrack

        //             1
        //      *     / \
        //      *    2   3
        //      *       / \
        //      *      4   5

        /*
         * paths are 1-2
         *           1-3-4
         *           1-3-5
         */

    public static void printPath(ArrayList<Integer>path){
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i)+"->");
        }
        System.out.println();
    }
    public static void printRoot2Leaf(Node root, ArrayList<Integer>path){
        if(root==null){
            return;
        }
        // path.add(root.data);// print root
        // printRoot2Leaf(root.left, path);// left
        // printRoot2Leaf(root.right, path);// right

        //path.remove(path.size()-1);// remove last ind

        path.add(root.data);// print root
        //leaf
        if(root.left==null && root.right==null){
            printPath(path);
        }else{//non leaf
            printRoot2Leaf(root.left, path);// left
            printRoot2Leaf(root.right, path);// right
        }

        path.remove(path.size()-1);// remove last ind

    }

    public static void main(String[] args) {
        int values[]={8,5,3,1,4,6,10,11,14};
        Node root=null;

        //ek ek value ko uthake insert karega
        for (int i = 0; i < values.length; i++) {
            root=insert(root, values[i]);
        }

        inorder(root);
        System.out.println();

        // if(search(root, 8)){
        //     System.out.println("found");
        // }else{
        //     System.out.println("not found");
        // }

        // delete(root, 4);
        // inorder(root);

        // printInRange(root, 6, 10);

        printRoot2Leaf(root, new ArrayList<>());
    }
}
