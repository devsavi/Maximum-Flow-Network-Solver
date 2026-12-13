public class Edge {
    int from;        
    int to;          
    int capacity;    
    int flow;        
    Edge residual;   

     
    public Edge(int from, int to, int capacity) {

        if (from < 0 || to < 0) {
            throw new IllegalArgumentException("Node IDs must be non-negative");
        }
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity must be non negative");
        }

        this.from = from;
        this.to = to;
        this.capacity = capacity;
        this.flow = 0; 
    }

     
    public int remainingCapacity() {
        return capacity - flow;
    }

     
    public void augment(int bottleNeck) {
        if (bottleNeck <= 0) {
            throw new IllegalArgumentException("Bottleneck flow must be positive");
        }
        if (bottleNeck > remainingCapacity()) {
            throw new IllegalArgumentException("Bottleneck exceeds remaining capacity");
        }

        flow += bottleNeck;
        residual.flow -= bottleNeck;
    }

     
    public boolean isResidual() {
        return capacity == 0;
    }

     
    @Override
    public String toString() {
        return String.format("Edge %d -> %d | Flow = %d / Capacity = %d", from, to, flow, capacity);
    }
}



