
//BRIDGE IN GRAPHS- Umdirected graphs
// dt[u] < low[v]
/*
 * bridge woh edge hi graph me jo hatane se graphs tukdo me bat jaega 
 *  bridge is an edge whosde deletion increases the graphs no. of connected components
 *  
*/

/*
 * vis[curr] = true;
dt[curr] = low[curr] = ++time;

for (each edge e from curr to neighbor) {
    
    if (e.dest == parent) {
        continue; // Skip the parent node
    }

    if (!vis[e.dest]) {   (jese jese dfs perform hoga and backtrack hoga har edge ke liye ye do conditions check hoge)
        perform -dfs(e.dest, ...);
        low[curr] = min(low[curr], low[e.dest]);

        if (dt[curr] < low[e.dest]) {
            print(curr + " -- " + e.dest); // It's a bridge ✅
        }
    } else {
        vis[e.dest] mtlb kahi aur se vis hua hai
        // Back edge encountered
        low[curr] = min(low[curr], dt[e.dest]);
    }
}

 */


//TARJANS ALGORITHM

// import java.util.*; 
// public class Graphs5 {
//     static class Edge{
//         int src;
//         int dest;

//         public Edge (int s, int d){
//             this.src=s;
//             this.dest=d;

//         }
//     } 
//     public static void createGraph(ArrayList<Edge>graph[]){
//         for (int i = 0; i < graph.length; i++) {
//             graph[i]=new ArrayList<Edge>();
//         }

//         graph[0].add(new Edge(0, 1));
//         graph[0].add(new Edge(0, 2));
//         graph[0].add(new Edge(0, 3));

    
//         graph[1].add(new Edge(1, 0));
//         graph[1].add(new Edge(1, 2));

//         graph[2].add(new Edge(2, 0));
//         graph[2].add(new Edge(2, 1));

//         graph[3].add(new Edge(3, 0));
//         graph[3].add(new Edge(3, 4));
//         graph[3].add(new Edge(3, 5));

//         graph[4].add(new Edge(4, 3));
//         graph[4].add(new Edge(4, 5));

//         graph[5].add(new Edge(5, 3));
//         graph[5].add(new Edge(5, 4));
//     }
//     public static void dfs(ArrayList<Edge> graph[], int curr, boolean vis[], int dt[], int low[], int[] time, int par){
//         vis[curr]=true;
//         dt[curr]=low[curr]=++time[0];

//         for (int i = 0; i < graph[curr].size(); i++) {
//             Edge e=graph[curr].get(i);
//             if(e.dest==par){
//                 continue;
//             }
//             if(!vis[e.dest]){
//                 dfs(graph, e.dest, vis, dt, low, time, curr);
//                 low[curr]=Math.min(low[curr], low[e.dest]);

//                 if(dt[curr]<low[e.dest]){
//                     System.out.println("bridge is "+curr+"-----"+e.dest);
//                 }
//             }else{
//                     low[curr]=Math.min(low[curr], dt[e.dest]);
//                 }
//         }
//     }
//     public static void getBridge(ArrayList<Edge> graph[], int v){
//         int dt[]=new int[v];
//         int low[]=new int[v];
//         // int time=0;
//         int[] time = new int[1];  // Use array to pass by reference

//         boolean vis[]= new boolean[v];
//         for(int i=0; i<v; i++){
//             if(!vis[i]){
//                 dfs(graph, i, vis, dt, low, time, -1);
//             }
//         }
//     }
//     public static void main(String[] args) {
//          int v=6;

//         @SuppressWarnings("unchecked")
//         ArrayList<Edge> graph[]=new ArrayList[v];
//         createGraph(graph);

//         getBridge(graph, v);
//     }
// }


//articulation point

//tc= O(v+e)

/*
 * case 1= parent is starting point of dfs->par=-1
 * case 2= vice versa
 * case 2.1= single rasta
 * case 2.2= cycle
 * 
 * child node?
 * 1. if neighbor is par= no
 * 2. if neighb is vissited, its backedge , its ancestor=no
 * 3. unvisited= yes
 * 
 */

import java.util.*;

public class Graphs5 {

    // Edge class representing an undirected edge
    static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }
    public static void dfs(ArrayList<Edge> graph[], int curr, int par, int dt[], int low[],boolean vis[], int[] time, boolean ap[]){
        vis[curr] = true;
        // dt[curr] = low[curr] = ++time;
        dt[curr]=low[curr]=++time[0];

        int children = 0;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            int neigh = e.dest;

            if (par == neigh) {
                continue;
            } else if (vis[neigh]) {
                low[curr] = Math.min(low[curr], dt[neigh]);
            } else {
                dfs(graph, neigh, curr, dt, low, vis, time, ap);
                low[curr] = Math.min(low[curr], low[neigh]);

                if (dt[curr] <= low[neigh] && par != -1) {
                    ap[curr] = true;
                }

                children++;
            }
        }

        if (par == -1 && children > 1) {
            ap[curr] = true;
        }
    }
    public static void getAP(ArrayList<Edge> graph[], int v){
        int dt[]=new int[v];
        int low[]=new int[v];
        // int time=0;
        int[] time = new int[1];  // Use array to pass by reference
        boolean vis[]= new boolean[v];
        boolean ap[]= new boolean[v];
        for(int i=0; i<v; i++){
            if(!vis[i]){
                dfs(graph, i, -1, dt, low, vis, time, ap);
            }
        }
        for (int i = 0; i < v; i++) {
            if(ap[i]){
                // System.out.println("AP: "+ap[i]);
                System.out.println("AP: "+i);

            }
        }

    }

    // Function to create the graph
    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 3));
    }

    // Main method
    public static void main(String args[]) {
        int V = 5;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[V];

        createGraph(graph);
        getAP(graph, V);

        
    }
}
