
// import java.util.*;

// public class Tree{
//     static class Node{
//         int data;
//         Node left,right;

//         public Node(int data){
//             this.data=data;
//             this.left=null;
//             this.right=null;
//         }
//     }

//     public static int height(Node root){ //O(n)  nodes ke hisab se calculate kare toh level 3 and height 3
//         if(root==null){
//             return 0;
//         }
//         int lh=height(root.left);
//         int rh=height(root.right);
//         return Math.max(lh,rh)+1;
//     }
//     public static int count(Node root){
//         if(root==null){
//             return 0;
//         }
//         int leftcount=count(root.left);
//         int rightcount=count(root.right);
//         return leftcount+ rightcount+1;
//     }
//     public static int sum(Node root){
//         if(root==null){
//             return 0;
//         }
//         int leftcount=sum(root.left);
//         int rightcount=sum(root.right);
//         return leftsum+ rightsum+root.data;
//     }
//     public static void main(String args[]){
//         /*
//                      1
//                     / \
//                    2   3
//                   / \ / \
//                  4  5 6  7

//         */
//         Node root=new Node(1);
//         root.left=new Node(2);    //node type ka root variable or object
//         root.right=new Node(3);
//         root.left.left=new Node(4);
//         root.left.right=new Node(5);
//         root.right.left=new Node(6);
//         root.right.right=new Node(7);     

//         System.out.println(height(root));               
//     }
// }


//relearn
//build tree preorder
import java.util.*;
public class Tree{
    static class Node{ // represents singlr node
        int data;
        Node left,right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    static class BinaryTree{
        static int idx =-1;

        public static Node buildTree(int[] nodes){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newNode=new Node(nodes[idx]);
            newNode.left=buildTree(nodes);
            newNode.right=buildTree(nodes);

            return newNode;
        }
    }

    //this block for preorder traversal
    public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);

    }
    //this block for inorder traversal
    public static void inorder(Node root){
        if(root==null){
            return;
        }
        
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);

    }
    //this block for postorder traversal
    public static void postorder(Node root){
        if(root==null){
            return;
        }
        
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");

    }
    //this block for levelorder traversal
    public static void levelorder(Node root){
        if(root==null){
            return;
        }
       Queue <Node> q= new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currNode=q.remove();
            if(currNode==null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                System.out.print(currNode.data+" ");
                if(currNode.left !=null){
                    q.add(currNode.left);
                }
                if(currNode.right!=null){
                    q.add(currNode.right);
                }
            }
        }


    }
    //count of nodes tc O(n)
    public static int countNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftNodes=countNodes(root.left);
        int rightNodes=countNodes(root.right);
        return leftNodes+rightNodes+1;
        
    }
    //sum of nodes
    public static int sumNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftSum=sumNodes(root.left);
        int rightSum=sumNodes(root.right);
        return leftSum+rightSum+root.data;
    }
    //height of tree   linear tc O(n)
    public static int heightNodes(Node root){
        if(root==null){
            return 0;
        }
        int leftH=heightNodes(root.left);
        int rightH=heightNodes(root.right);
        int myHeight=Math.max(leftH, rightH)+1;
        return myHeight;
    }
    //diameter of a tree
    //adobe , snapdeal
    //diameter is the no. of nodes in the longest path between nay 2 nodes
    static class TreeInfo{
        int ht;
        int diam;

        TreeInfo(int ht, int diam){
            this.ht=ht;
            this.diam=diam;
        }

    }
    public static TreeInfo diameter(Node root){
        if(root==null){
            return new TreeInfo(0, 0);
        }
        TreeInfo left=diameter(root.left);
        TreeInfo right=diameter(root.right);

        int myHeight=Math.max(left.ht, right.ht)+1;

        int diam1=left.diam;
        int diam2=right.diam;
        int diam3=left.ht+right.ht+1;

        int myDiam=Math.max(Math.max(diam1, diam2), diam3);

        return new TreeInfo(myHeight, myDiam);

    }


    //fang
    //subtree of another tree

    public static void isSubtree(Node root){
        
    }

    public static void main(String[] args) {
        int[] nodes={1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree =new BinaryTree();
        Node root= tree.buildTree(nodes);
        // System.out.println(root.data);
        preorder(root);
        System.out.println();
        inorder(root);
        System.out.println();
        postorder(root);
        System.out.println();
        levelorder(root);
        System.out.println(countNodes(root));
        System.out.println(sumNodes(root));
        System.out.println(heightNodes(root));

        System.out.println(diameter(root).diam);


    }

}


/*
 * Traversals
 * 1. preorder traversal
 *      root
 *      left subtree
 *      right subtree
 * 
 * 2.inorder traversal  tc O(n)
 *      left subtree
 *      root
 *      right subtree
 * 
 * 3.postorder traversal  tc O(n)
 *      left subtree
 *      right subtree
 *      root
 * 
 * 4.levelorder traversal
 *      no recurrsion
 *      use iteration and queue
 */