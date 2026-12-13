import java.util.*;




class FordFulkerson {
    Graph graph;         
    int source;          
    int sink;            
    int maxFlow = 0;     
    List<List<Integer>> augmentingPaths = new ArrayList<>();  
    long executionTime;

     
    public FordFulkerson(Graph graph, int source, int sink) {
        this.graph = graph;
        this.source = source;
        this.sink = sink;
    }

     
    public int run() {
        while (true) {
            Edge[] prev = new Edge[graph.n];             
            boolean[] visited = new boolean[graph.n];    
            Stack<Integer> stack = new Stack<>();        
            stack.push(source);
            visited[source] = true;

             
            while (!stack.isEmpty()) {
                int u = stack.pop();
                for (Edge e : graph.getEdges(u)) {
                    int v = e.to;
                    if (!visited[v] && e.remainingCapacity() > 0) {
                        visited[v] = true;
                        prev[v] = e;
                        stack.push(v);
                    }
                }
            }

             
            if (!visited[sink]) break;

             
            int bottleNeck = Integer.MAX_VALUE;
            for (int v = sink; v != source; v = prev[v].from) {
                bottleNeck = Math.min(bottleNeck, prev[v].remainingCapacity());
            }

             
            List<Integer> path = new ArrayList<>();
            for (int v = sink; v != source; v = prev[v].from) {
                Edge e = prev[v];
                e.augment(bottleNeck);
                path.add(0, e.from);  
            }
            path.add(sink);  
            augmentingPaths.add(path);

             
            maxFlow += bottleNeck;
        }
        return maxFlow;
    }

     
    public void printResults() {
        System.out.println("┌───────────────────────────────────────┐");
        System.out.println("│          MAX FLOW SIMULATION          │");
        System.out.println("└───────────────────────────────────────┘");
        for (int i = 0; i < augmentingPaths.size(); i++) {
            List<Integer> path = augmentingPaths.get(i);
            StringBuilder pathString = new StringBuilder("[");
            for (int j = 0; j < path.size(); j++) {
                pathString.append(path.get(j));
                if (j < path.size() - 1) {
                    pathString.append(" -> ");
                }
            }
            pathString.append("]");
            System.out.println("Augmenting path " + (i + 1) + ": " + pathString);
        }

        System.out.println("\n-----------------------------------------\n");

        System.out.println("┌───────────────────────────────┐");
        System.out.println("│          FINAL FLOWS          │");
        System.out.println("└───────────────────────────────┘");
        for (int i = 0; i < graph.n; i++) {
            for (Edge e : graph.getEdges(i)) {
                if (!e.isResidual())   
                    System.out.println(e);
            }
        }

        System.out.println("\nTotal Maximum Flow from " + source + " to " + sink + " = " + maxFlow);
    }
}

