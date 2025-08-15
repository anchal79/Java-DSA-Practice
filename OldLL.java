public class OldLL {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;  //........one node is created
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;              // static isliye qki same size ke andar changes 

    public void addfirst(int data){                 //O(1)
        //step1 =create new node
        Node newNode=new Node(data);
        size++;

        if(head==null){
            head=tail=newNode;
            return;                 //yane linkedlist kahli hai
        }

        //step2  newNode =head
        newNode.next=head;

        //step3  head=newNode
        head=newNode;
    }

    public void addlast(int data){              //O(1)
        Node newNode=new Node(data);
        size++;
       
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }
    public void print(){                          //O(n) linear tc
        if(head==null){
            System.out.println("ll is empty");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void add(int idx, int data){
        if(idx==0){
            addfirst(data);
            return;
        }
        
        Node newNode=new Node(data);
        size++;
        Node temp=head;
        int i=0;

        while(i<idx-1){
            temp=temp.next;
            i++;
        }
        newNode.next=temp.next;
        temp.next=newNode;
    }
    public int removefirst(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val=head.data;
            head=tail=null;
            size--;
            return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;
    }
    public int removelast(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val=head.data;
            head=tail=null;
            size--;
            return val;
        }
        Node prev=head;
        for(int i=0; i<size-2; i++){
            prev=prev.next;
        }
        int val=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;
    }
    public static int itrsearch(int key){
        Node temp=head;
        int i=0;

        while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }
    public static int helper(Node head, int key){
        if(head==null){
            return 0;
        }
        if(head.data==key){
            return 0;
        }
        int idx=helper(head.next,key);
        if(idx==-1){
            return -1;
        }
        return idx+1;
    }
    public static int recsearch(int key){
        return helper(head,key);
    }

    public void reverse(){                          //O(n)
        Node prev=null;
        Node curr=tail=head;
        Node next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }

    public void deletenthfromend(int n){
        //calculate size
        int sz=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            sz++;
        }
        if(n==sz){
            head=head.next;
            return;
        }
        //sz-n
        int i=1;
        int itofind=sz-n;
        Node prev=head;
        while(i<itofind){
            prev=prev.next;
            i++;
        }
        prev.next=prev.next.next;
        return;
    }

    //slow fast approach
    public Node findMid(Node head){
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;//+1
            fast=fast.next.next;//+2
        }
        return slow; //slow is my midnode
    }
    // public boolean checkpalimdrome(){
    //     if(head==null || head.next=null){
    //         return true;
    //     }
    //     //step1 find mid 
    //     Node midNode=findMid(head);

    //     //step2 reverse 2nd half
    //     Node prev=null;
    //     Node curr=midNode;
    //     Node next;
    //     while(curr!=null){
    //         next=curr.next;
    //         curr.next=prev;
    //         prev=curr;
    //         curr=next;
    //     }
    //     Node right=prev;
    //     Node left=head;

    //     //step3 check left half and right half 
    //     while(right!=null){
    //         if(left.data!=right.data){
    //             return false;
    //         }
    //         left=left.next;
    //         right=right.next;
    //     }
    //     return true;
    // }

    public static boolean iscycle(){
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;

            if(slow==fast){
                return true;
            }
        }
        return false;
    }

    public static void removecycle(){
        //detect cycle
        Node slow=head;
        Node fast=head;
        boolean cycle=false;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(fast==slow){
                cycle=true;
                break;
            }
        }
        if(cycle==false){
            return;
        }

        //find meeting point
        slow=head;
        Node prev=null;
        while(slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next.next;
        }

        //remove cycle  last.next=null
        prev.next=null;
    }

    public static void main(String args[]){
        // LinkedList ll= new LinkedList();
        
        // ll.addfirst(2);
        // ll.addfirst(1);
        // ll.addlast(2);
        // ll.addlast(1);
        // //ll.add(2,3);
        // //ll.removefirst();
        // //ll.removelast();
        
        // ll.print();
        // //System.out.println(recsearch(5));
        // //System.out.println(ll.size);
        // //ll.reverse();
        // //ll.deletenthfromend(2);             //2 yane 2nd node ..1st noed 2nd node
        // //ll.print();
        // System.out.println(ll.checkpalimdrome());
        head=new Node(1);
        Node temp=new Node(2);
        head.next=temp;
        head.next.next=new Node(3);
        head.next.next.next=temp;
        //1-2-3-2
        System.out.println(iscycle());
        removecycle();
        System.out.println(iscycle());

    }
}
