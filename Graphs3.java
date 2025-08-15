

// //djkstra algorithm
// //tc=O(E   +  E logV)
// //     |       |
// //   traverse  PQ

// import java.util.*;

// public class Graphs3 {
//     static class Edge {
//         int src;
//         int dest;
//         int wt;

//         public Edge(int s, int d, int w) {
//             this.src = s;
//             this.dest = d;
//             this.wt = w;
//         }
//     }

//     public static void createGraph(ArrayList<Edge> graph[]) {
//         for (int i = 0; i < graph.length; i++) {
//             graph[i] = new ArrayList<Edge>();
//         }

//         graph[0].add(new Edge(0, 1, 2));
//         graph[0].add(new Edge(0, 2, 4));

//         graph[1].add(new Edge(1, 3, 7));
//         graph[1].add(new Edge(1, 2, 1));

//         graph[2].add(new Edge(2, 4, 3));

//         graph[3].add(new Edge(3, 5, 1));

//         graph[4].add(new Edge(4, 3, 2));
//         graph[4].add(new Edge(4, 5, 5));
//     }

//     public static class Pair implements Comparable<Pair> {
//         int node;
//         int dist;

//         public Pair(int n, int d) {
//             this.node = n;
//             this.dist = d;
//         }

//         @Override
//         public int compareTo(Pair p2) {
//             return this.dist - p2.dist;
//         }
//     }

//     // Time Complexity: O(E log V)

//     /*
//      * we use a dist array
//      * a priority queue
//      * and a vis array
//      */
//     public static void dijkstra(ArrayList<Edge>[] graph, int src, int v) {
//         PriorityQueue<Pair> pq = new PriorityQueue<>();//Creates a min-heap (priority queue) to always process the node with the shortest current distance.

//         int[] dist = new int[v];//Creates an array to store the minimum distance from the source to each vertex.

//         // Arrays.fill(dist, Integer.MAX_VALUE);
//         for(int i=0; i<v; i++){
//             if(i!=src){
//                 dist[i]=Integer.MAX_VALUE;
//             }
//         }//Initializes distances of all nodes to infinity (except the source, which remains 0 by default).
//         dist[src] = 0;//Sets the source distance to 0, since the distance from the source to itself is always 0.

//         boolean[] vis = new boolean[v];//Creates a visited array to keep track of processed nodes so we don’t revisit them.

//         pq.add(new Pair(src, 0));//Adds the source node to the priority queue with distance 0.

//         while (!pq.isEmpty()) {
//             Pair curr = pq.remove();//shorteest  -Removes the node with the shortest current distance from the queue.

//             if (!vis[curr.node]) {//If this node hasn’t been visited yet, then process it.
//                 vis[curr.node] = true;// Mark the current node as visited so it won’t be processed again.

//                 for (int i = 0; i < graph[curr.node].size(); i++) {// Loop over all adjacent edges from the current node.
//                     Edge e = graph[curr.node].get(i);//Get each edge connected to the current node.

//                     int u = e.src;
//                     int dest = e.dest;//Extract the source and destination nodes of the current edge.

//                     if (dist[u] + e.wt < dist[dest]) { // relaxation -  Check if going through this edge gives a shorter path to dest (relaxation step).
//                         dist[dest] = dist[u] + e.wt;// Update the distance to dest with the new shorter value.
//                         pq.add(new Pair(dest, dist[dest]));//Add the updated node to the priority queue with its new distance.
//                     }
//                 }
//             }
//         }

//         for (int i = 0; i < v; i++) {
//             System.out.print(dist[i] + " ");// Print the final shortest distances from the source to every vertex.
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         int v = 6; // only 0 to 4 nodes are used
//         @SuppressWarnings("unchecked")
//         ArrayList<Edge>[] graph = new ArrayList[v];

//         createGraph(graph);
//         dijkstra(graph, 0, v);
//     }
// }





//...........

import java.util.*;
public class Graphs3{

    static class Edge {
        int src;
        int dest;
        int wt;
   
        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }

    
    }

    public static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        // Adding edges
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, -4));

        graph[2].add(new Edge(2, 3, 2));

        graph[3].add(new Edge(3, 4, 4));

        graph[4].add(new Edge(4, 1, -1));
    }
    public static void bellmanFord(ArrayList<Edge> graph[], int src, int v){

        int[] dist = new int[v];//Creates an array to store the minimum distance from the source to each vertex.
        for(int i=0; i<v; i++){
            if(i!=src){
                dist[i]=Integer.MAX_VALUE;
            }
        }//Initializes distances of all nodes to infinity (except the source, which remains 0 by default).
        
        //bahar wala loop v-1 barr chalega 
        for(int k=0; k<v-1; k++){//O(v)
            //O(E)
            for(int i=0; i<v; i++){
                for(int j=0; j<graph[i].size(); j++){
                    Edge e=graph[i].get(j);

                    int u = e.src;
                    int dest = e.dest;//Extract the source and destination nodes of the current edge.

                    if (dist[u] !=Integer.MAX_VALUE && dist[u]+e.wt < dist[dest]) { // relaxation -  Check if going through this edge gives a shorter path to dest (relaxation step).
                        dist[dest] = dist[u] + e.wt;// Update the distance to dest with the new shorter value.
                    }
                }
            }
        }

        //detect
        for(int i=0; i<v; i++){
            for(int j=0; j<graph[i].size(); j++){
                Edge e=graph[i].get(j);

                int u = e.src;
                int dest = e.dest;//Extract the source and destination nodes of the current edge.
                if (dist[u] !=Integer.MAX_VALUE && dist[u]+e.wt < dist[dest]) { // relaxation -  Check if going through this edge gives a shorter path to dest (relaxation step).
                    System.out.println("neg wt cycle");
                }
            }
        }
        

        


        for (int i = 0; i < dist.length; i++) {
            System.out.print(dist[i] + " ");// Print the final shortest distances from the source to every vertex.
        }
        System.out.println();

        
    }


    public static void main(String[] args) {
        int V = 5;

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        bellmanFord(graph, 0, V);

    }


}
    



