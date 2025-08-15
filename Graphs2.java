
// cycle detection 
/*
      dfs ki approach use karenge
      recurrsion stack namm ka array use karenge kyuki stack se pop karenge toh O(n)
      islye array i.e less tc 

      💡 What is rec[]?
      It's like a "currently exploring path" marker. If a node is visited and is in the rec[] → you're revisiting a node in the same DFS branch → Cycle.



      cycle dete
     * koi esa neighbour jo already stack me exits karta hai
*/
    
// import java.util.*;

// public class Graphs2 {
//     static class Edge{
//         int src;
//         int dest;

//         public Edge(int s, int d){
//             this.src=s;
//             this.dest=d;
//         }
//     }
//     public static void createGraph(ArrayList<Edge>graph[]){
//         for (int i = 0; i < graph.length; i++) {
//             graph[i]=new ArrayList<Edge>();
//         }
//         graph[0].add(new Edge(0,2));
//         graph[1].add(new Edge(1,0));
//         graph[2].add(new Edge(2,3));
//         graph[3].add(new Edge(3,0));

//     }
//     //tc=dfs tc=O(v+e)
//     public static boolean isCycleDirected( ArrayList<Edge> graph[], boolean vis[], int curr, boolean rec[]){
//          /*
//          * Mark the current node as visited.
//           Also mark it as part of the current recursion stack.
//          */
//         vis[curr]=true;
//         rec[curr]=true;

//         for (int i = 0; i < graph[curr].size(); i++) {
//             Edge e=graph[curr].get(i);//Loop through all the neighbors of the current node curr.
//             if(rec[e.dest]){
//                 return true;//If the destination node e.dest is already in the recursion stack, that means we've come back to a node in the same path → Cycle detected!
//             }else if(!vis[e.dest]){
//                 if(isCycleDirected(graph, vis, e.dest, rec)){
//                     return true;
//                 }
//             }
            
//         }

//         rec[curr]=false;//Once we're done with all neighbors, remove the current node from the recursion stack (i.e., done exploring this path).
//         return false;//If none of the neighbors led to a cycle, return false.
//     }
//     public static void main(String[] args) {
//         int v=4;
//         @SuppressWarnings("unchecked")
//         ArrayList<Edge>graph[]=new ArrayList[v];
//         createGraph(graph);

//         boolean vis[]=new boolean[v];
//         boolean rec[]=new boolean[v];
//         for (int i = 0; i < v; i++) {
//             //System.out.println(isCycleDirected(graph, new boolean[v], 0, new boolean [v]));
//             boolean isCycle=isCycleDirected(graph, new boolean[v], 0, new boolean [v]);
//             if(isCycle){
//                 System.out.println(isCycle);
//                 break;
//             }

//         }

//     }
// }


//topological sorting
/*
 * topological sorting is used over the DAG i.e directed acyclic graph
 * it shows how the dependencies perform 
 */

// import java.util.*;
// public class Graphs2 {
//     static class Edge{
//         int src;
//         int dest;

//         public Edge(int s, int d){
//             this.src=s;
//             this.dest=d;
//         }
//     }
//     public static void createGraph(ArrayList<Edge>graph[]){
//         for (int i = 0; i < graph.length; i++) {
//             graph[i]=new ArrayList<Edge>();
//         }
//         graph[2].add(new Edge(2,3));

//         graph[3].add(new Edge(3,1));
        
//         graph[4].add(new Edge(4,0));
//         graph[4].add(new Edge(4,1));
        
//         graph[5].add(new Edge(5,0));
//         graph[5].add(new Edge(5,2));


//     }
//     public static void topSortUtil(ArrayList<Edge> graph[], int curr, boolean vis[], Stack<Integer> stack){
//         vis[curr]=true;

//         for (int i = 0; i < graph[curr].size(); i++) {
//             Edge e=graph[curr].get(i);

//             if(!vis[e.dest]){
//                 topSortUtil(graph, e.dest, vis, stack);
//             }
            
//         }
//         stack.push(curr);
//     }
//     public static void topSort(ArrayList<Edge> graph[], int v){
//         boolean vis[]=new boolean[v];
//         Stack<Integer> stack=new Stack<>();

//         for (int i = 0; i < v; i++) {
//             if(!vis[i]){
//                 topSortUtil(graph, i, vis, stack);
//             }
            
//         }
//         while(!stack.isEmpty()){
//                 System.out.print(stack.pop()+" ");
//             }
//     }
//     public static void main(String[] args) {
//         int v=6;

//         @SuppressWarnings("unchecked")
//         ArrayList<Edge> graph[]=new ArrayList[v];
//         createGraph(graph);

//         topSort(graph, v);
//     }
// }


//cycle detechtion in undirected graphs
// using dfs
//cycle condition= back edge= if neighbor is already visited and not a parent
 
 import java.util.*;
public class Graphs2 {
    static class Edge{
        int src;
        int dest;

        public Edge(int s, int d){
            this.src=s;
            this.dest=d;
        }
    }
    public static void createGraph(ArrayList<Edge>graph[]){
        for (int i = 0; i < graph.length; i++) {
            graph[i]=new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 4));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));
        // graph[1].add(new Edge(1, 4));

        graph[2].add(new Edge(2, 1));
        graph[2].add(new Edge(2, 3));

        graph[3].add(new Edge(3, 2));

        graph[4].add(new Edge(4, 0));
        // graph[4].add(new Edge(4, 1));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 4));

    }
    //tc=O(v+e)
    public static boolean isCycleUndirected(ArrayList<Edge> graph[], boolean vis[], int curr, int par){
        vis[curr]=true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e=graph[curr].get(i);

            if(vis[e.dest] && e.dest!=par){
                return true;
            }
            else if(!vis[e.dest]){
                if(isCycleUndirected(graph, vis, e.dest, curr)){
                    return true;
                }

            }
        }
        return false;
    }
    public static void main(String[] args) {
        int v=6;

        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[]=new ArrayList[v];
        createGraph(graph);

        System.out.println(isCycleUndirected(graph, new boolean[v], 0, -1));

        
    }

}