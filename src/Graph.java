import  java.util.*;




class Graph {
    List<Edge>[] adj;  
    int n;             

     
    public Graph(int n) {
        this.n = n;
        adj = new List[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
    }

     
    public void addEdge(int from, int to, int capacity) {
        Edge forward = new Edge(from, to, capacity);      
        Edge backward = new Edge(to, from, 0);    

         
        forward.residual = backward;
        backward.residual = forward;

        adj[from].add(forward);  
        adj[to].add(backward);   

    }

     
    public List<Edge> getEdges(int node) {
        return adj[node];
    }
}
