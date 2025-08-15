

/*
 * graph traversals
 * 
 * breadth first search= go to immediate neighbour first= indirect level order traversal
 * uses queue
 * tc=O(V+E) total no. of vertices + total no. of edges
 * 
 * 
 * depth first search=keep going to the 1st neighbor
 * depth= recurrsion
 */

import java.util.*;
import java.util.Arrays; 
public class Graphs {

    static class Edge{
        int src;
        int dest;
        // int wt;

        public Edge(int s, int d){
            this.src=s;
            this.dest=d;
            // this.wt=w;
        }
    }
    public static void createGraph(ArrayList<Edge>graph[]){
        for (int i = 0; i < graph.length; i++) {
            graph[i]=new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
        graph[5].add(new Edge(5, 6));

        graph[6].add(new Edge(6, 5));

    }
    //bfs and dfs very very imp 

    //BFS TRAVERSAL

    public static void bfs(ArrayList<Edge>graph[], int v, boolean vis[], int start){
        Queue<Integer> q=new LinkedList<>();//Creates a queue to help BFS traverse level by level
        // q.add(0);
        q.add(start);//Adds the start node into the queue

        while(!q.isEmpty()){
            int curr=q.remove();// har baar queue se curr ko nikalna  Pops the front node from the queue to explore its neighbors//This node is called curr (current)
            if(vis[curr]==false){
                System.out.print(curr+" ");
                vis[curr]=true;

                for (int i = 0; i < graph[curr].size(); i++) {// neighbors dekne ke liye
                    Edge e=graph[curr].get(i); // neighbors dekhne ke liye
                    q.add(e.dest);// Loop through all neighbors of curr//For each neighbor (e.dest), add it to the queue// Even if it’s already visited, it will be ignored next time
                    
                }
            }

        }
    }

    //DFS

    public static void dfs(ArrayList<Edge>graph[], int curr, boolean vis[]){
       System.out.print(curr+" ");
       vis[curr]=true;

       for(int i=0; i<graph[curr].size(); i++){
            Edge e=graph[curr].get(i);
            if(!vis[e.dest]) {
                dfs(graph, e.dest, vis);
            }   
        }
    }


    public static void printAllPath(ArrayList<Edge> graph [], boolean vis[], int curr, String path, int tar){
        if(curr==tar){
            System.out.println(path);
            return;
        }
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e=graph[curr].get(i);
            if(!vis[e.dest]){
                vis[curr]=true;
                printAllPath(graph, vis, e.dest, path+e.dest, tar);
                vis[curr]=false;
            }
        }
    }

    
    public static void main(String[] args) {
        int v=7;

        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[]= new ArrayList[v];

        createGraph(graph);
        boolean vis[]=new boolean[v];
        
        System.out.println("DFS Traversal:");
        for (int i = 0; i < v; i++) {
            if (!vis[i]) {
                dfs(graph, i, vis);
            }
        }

        // Reset visited for BFS
        System.out.println("\n\nBFS Traversal:");
        Arrays.fill(vis, false);
        for (int i = 0; i < v; i++) {
            if (!vis[i]) {
                bfs(graph, v, vis, i);
            }
        }
        System.out.println();

        int src=0, tar=5;
        printAllPath(graph, new boolean[v], src, "0", tar);


    }
}