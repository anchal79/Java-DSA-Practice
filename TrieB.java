/*
 * trie is a data structure 
 * trie is a k-ary tree
 * like bst is a bin-ary tree
 * 
 * 
 * skewed bst means kisi ek taraf jhuka hua
 * skewed bst tc=O(h)=O(n)  bcoz h=n
 * 
 * AVL is a balanced bst  h=log n
 * 
 * tc of trie is better than these two
 * 
 * tc of trie=O(L)
 * L=length of word
 */

public class TrieB {
    static class Node{
        Node[] children;
        boolean eow;

        public Node(){
            children=new Node[26];
            for(int i=0; i<26; i++){
                children[i]=null;
            }
            eow=false;

        }
    }
    static Node root= new Node();
    public static void insert(String word){
        Node curr=root;
        for(int i=0; i<word.length(); i++){ //O(L)
            int idx= word.charAt(i) - 'a';// idx milega

            if(curr.children[idx]==null){
                //add new node
                curr.children[idx]=new Node();
            }
            if(i==word.length()-1){
                curr.children[idx].eow=true;
            }
            curr=curr.children[idx];//update rpot, root age badega


        }
    }
    public static boolean search(String key){//O(L); L=key ki length
        Node curr=root;
         for(int i=0; i<key.length(); i++){ 
            int idx= key.charAt(i) - 'a';// idx milega
            Node node=curr.children[idx];

            if(curr.children[idx]==null){
                //add new node
                curr.children[idx]=new Node();
            }
            if(i==key.length()-1 && curr.children[idx].eow==false){
                return false;
            }
            curr=curr.children[idx];//update rpot, root age badega


        }
        return true;
    }

    //wordBreak problem

    // public static boolean wordBreak(String key){
    //     if(key.length()==0){
    //         return true;
    //     }
    //     for(int i=1; i<key.length(); i++){
    //         String firstPart=key.substring(0, i);
    //         String secPart=key.substring(i);

    //         if(search(firstPart) && wordBreak(secPart)){
    //             return true;
    //         }
    //     }
        
    //     return false;

    // }

    //startswith problem
    // public static boolean startWith(String prefix){
    //     Node curr=root;

    //     for(int i=0; i<prefix.length(); i++){
    //         int idx=prefix.charAt(i)-'a';

    //         if(curr.children[idx]==null){
    //             return false;
    //         }
    //         curr=curr.children[idx];
    //     }
    //     return true;
    // }
    //

    //count uniique substrings

    /*
     * 1.find all the suffix of the string
     * 2.create a trie from suffix
     * 3.total nodes of the trie=count of unique prefix
     */

    public static int countNode(Node root){
        if(root==null){
            return 0;
        }
        int count=0;
        for(int i=0; i<26; i++){
            if(root.children[i]!=null){
                count+=countNode(root.children[i]);

            }
        }
        return count+1;

    }

    //longest word with all prefixes
    /*
     * trie=all unique prefixes
     */
    public static String ans="";

    public static void longestWord(Node root, StringBuilder temp){
        if(root==null){
            return;
        }
        for(int i=0; i<26; i++){
            if(root.children[i]!=null && root.children[i].eow==true){
                temp.append((char)(i+'a'));
                if(temp.length()> ans.length()){
                    ans= temp.toString(); 
                }
                longestWord(root.children[i], temp);

                temp.deleteCharAt(temp.length()-1);
            }
        }
    }

    
    public static void main(String[] args) {
        // String words[]={"i", "like", "sam", "samsung", "mobile"};
        // String key="ilikesamsung";
        // for(int i=0; i<words.length; i++){    
        //     insert(words[i]);
        // }
        // // System.out.println(search("the"));
        // // System.out.println(search("thor"));
        
        // System.out.println(wordBreak(key));
        // System.out.println(startWith(prefix));
        

        //step 1 and 2
        // String str="ababa";

        // for(int i=0; i<str.length(); i++){
        //     String suffix=str.substring(i);
        //     System.out.println(suffix);
        //     insert(suffix);
        // }
        // System.out.println(countNode(root));


        String words[]={"a", "banana", "app", "appl", "ap", "apply", "apple"};
        for(int i=0; i<words.length; i++){    
            insert(words[i]);
        }

        longestWord(root, new StringBuilder(""));
        System.out.println(ans);


    }
}

