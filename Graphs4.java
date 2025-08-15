// //prims algorithm- directed graph
// /*

// tc =O(E logE)

//  * wee use vis array 
//  * and priority queue for tracking the mst ele and non mst ele 
//  * pq will sort the non mst ele
//  * 
//  * 
//  * loop jab tk pq khali nai ho jati
//  * usme se curr ele nikalungi jiska min cost
//  * 
//  * agra node vis nahi hai toh usko vis karenge 
//  * uske cost ko add karenge
//  * 
//  * check kareng eneighbors ke liye 
//  * agar non vis then add in pq
//  */
// import java.util.*;
// public class Graphs4 {
//     static class Edge{
//         int src;
//         int dest;
//         int wt;

//         public Edge (int s, int d, int w){
//             this.src=s;
//             this.dest=d;
//             this.wt=w;

//         }
//     } 
//     public static void createGraph(ArrayList<Edge>graph[]){
//         for (int i = 0; i < graph.length; i++) {
//             graph[i]=new ArrayList<Edge>();
//         }
//         graph[0].add(new Edge(0, 1, 10));
//         graph[0].add(new Edge(0, 2, 15));
//         graph[0].add(new Edge(0, 3, 30));

//         graph[1].add(new Edge(1, 0, 10));
//         graph[1].add(new Edge(1, 3, 40));

//         graph[2].add(new Edge(2, 0, 15));
//         graph[2].add(new Edge(2, 3, 50));

//         graph[3].add(new Edge(3, 1, 40));
//         graph[3].add(new Edge(3, 2, 50));

//     }
//     public static class Pair implements Comparable<Pair>{
//         int node;
//         int cost;

//         public Pair(int n, int c){
//             this.node=n;
//             this.cost=c;

//         }
//         @Override
//         public int compareTo(Pair p2){
//             return this.cost-p2.cost;//ascending
//             //return Integer.compare(this.cost, p2.cost);

//         }
//     }
//     public static void primsAlgo(ArrayList<Edge> graph[], int v){
//         PriorityQueue<Pair> pq=new PriorityQueue<>();//nonmst
//         boolean vis[]=new boolean[v];//mst
//         pq.add(new Pair(0, 0));

//         int mstCost=0;

//         while(!pq.isEmpty()){
//             Pair curr=pq.remove();
//             if(!vis[curr.node]){
//                 vis[curr.node]=true;
//                 mstCost+=curr.cost;

//                 for(int i=0; i<graph[curr.node].size(); i++){
//                     Edge e=graph[curr.node].get(i);
//                     if(!vis[e.dest]){
//                         pq.add(new Pair(e.dest, e.wt));
//                     }
//                 }
//             }
//         }
//         System.out.println("min cost of mst= "+mstCost);
//     }
//     public static void main(String[] args) {
//         int v=4;

//         @SuppressWarnings("unchecked")
//         ArrayList<Edge> graph[]=new ArrayList[v];
//         createGraph(graph);

//         primsAlgo(graph, v);
//     }
// }



//Kosarajus algorithm
/*
 * tc =O(V+E)
 * steps
 * 1. get nodes in the stack (topological sort)
 * 2. transpose the graph
 * 3. do dfs according to stack nodes on the transpose graph
 * 
 */

 import java.util.*;
public class Graphs4 {
    static class Edge{
        int src;
        int dest;

        public Edge (int s, int d){
            this.src=s;
            this.dest=d;

        }
    } 
    public static void createGraph(ArrayList<Edge>graph[]){
        for (int i = 0; i < graph.length; i++) {
            graph[i]=new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));

        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 4));

    
    } 
    public static void topSort(ArrayList<Edge> graph[], int curr, boolean vis[], Stack<Integer> s){
        vis[curr]=true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e=graph[curr].get(i);
            if(!vis[e.dest]){
                topSort(graph, e.dest, vis, s);
            }
        }
        s.push(curr);
    }
        public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[]){
            vis[curr]=true;
            System.out.print(curr+" ");

            for(int i=0; i<graph[curr].size(); i++){
                Edge e=graph[curr].get(i);
                if(!vis[e.dest]){
                    dfs(graph, e.dest, vis);
                }
            }

        }


    public static void kosarajuAlgo(ArrayList<Edge> graph[], int v){
        //step1 O(v+e)
        Stack<Integer> s=new Stack<>();
        boolean vis[]=new boolean[v];
        for(int i=0; i<v; i++){
            if(!vis[i]){
                topSort(graph, i, vis, s);
            }
        }

        //step2 O(v+e)
        @SuppressWarnings("unchecked")
        ArrayList<Edge> transpose[]=new ArrayList[v];
        for (int i = 0; i < graph.length; i++) {
            vis[i]=false;
            transpose[i]=new ArrayList<Edge>();
        }
        for(int i=0; i<v; i++){//vertices loop
            for(int j=0; j<graph[i].size(); j++){// har ek vertex ka neighbor
                Edge e =graph[i].get(j);// edge //e.src(i)->e.dest
                transpose[e.dest].add(new Edge(e.dest, e.src));

            }
        }

        //step3 
        while(!s.isEmpty()){
            int curr=s.pop();
            if(!vis[curr]){
                dfs(transpose, curr, vis);
                System.out.println();

            }

        }


    }
     public static void main(String[] args) {
        int v=5;

        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[]=new ArrayList[v];
        createGraph(graph);

        kosarajuAlgo(graph, v);

    
    }

}