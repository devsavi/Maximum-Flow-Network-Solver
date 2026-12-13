# Maximum Flow Network Solver

A Java command-line application that calculates the maximum possible flow through a directed, capacity-limited network. The project uses the Ford-Fulkerson algorithm with an iterative depth-first search implemented using a stack.

The source node is node `0`, and the sink node is the final node in the network. The default network is read from `network.txt`, and the application prints every augmenting path, every final edge flow, and the total maximum flow.

## Example Output

### Final Edge Flows

![Maximum flow final edge flows](image1.png)

The final-flows view lists each original edge, its assigned flow, and its capacity.

### Augmenting Paths

![Maximum flow augmenting paths](image2.png)

The augmenting-path view shows the source-to-sink paths that the algorithm uses to increase the total flow.

For the included network, the result is:

```text
Total Maximum Flow from 0 to 4097 = 4097
```

## What This Project Does

Given:

- A directed network of nodes and edges
- A capacity for every edge
- A source node
- A sink node

the solver determines how much flow can be sent from the source to the sink without exceeding any edge capacity.

### Ford-Fulkerson Process

1. Start with no flow.
2. Build a residual graph containing forward and reverse edges.
3. Search for an augmenting path from the source to the sink.
4. Find the smallest remaining capacity on that path.
5. Increase flow on forward edges and decrease flow on the matching residual edges.
6. Repeat until no source-to-sink augmenting path remains.
7. Print all augmenting paths and the final edge flows.

The residual edge makes it possible to undo or redirect previous flow assignments when a later path provides a better solution.

## Project Structure

```text
Maximum-Flow-Network-Solver/
├── src/
│   ├── Main.java                 # Application entry point
│   ├── FlowNetworkParser.java    # Reads network.txt into a graph
│   ├── Graph.java                # Stores the graph and residual adjacency lists
│   ├── Edge.java                 # Stores edge capacity and flow
│   └── FordFulkerson.java        # Runs the maximum-flow algorithm
├── network.txt                   # Default network input
├── image1.png                    # Final flows screenshot
├── image2.png                    # Augmenting paths screenshot
├── .gitignore
└── README.md
```

### Main Components

- `Main` loads `network.txt`, validates the graph, selects node `0` as the source and node `n - 1` as the sink, and starts the solver.
- `FlowNetworkParser` parses the node count and edge definitions.
- `Graph` stores each node's outgoing edge and residual-edge lists.
- `Edge` stores the start node, end node, capacity, flow, and a reference to its residual edge.
- `FordFulkerson` searches for augmenting paths, changes flow, and prints the results.

## Requirements

- Java Development Kit (JDK) 8 or newer
- A terminal with access to `javac` and `java`

Verify Java is installed:

```powershell
java -version
javac -version
```

## Running the Project

Run the commands from the project root, where `network.txt` is located:

```powershell
cd "D:\My Projects\Maximum-Flow-Network-Solver"
javac -encoding UTF-8 .\src\*.java
java -cp src Main
```

The compilation step creates `.class` files in `src/`. The second command executes `Main.main()`.

To rerun the compiled program without recompiling:

```powershell
java -cp src Main
```

### One-Command Alternative

PowerShell 5.1 or later:

```powershell
javac -encoding UTF-8 .\src\*.java; if ($LASTEXITCODE -eq 0) { java -cp src Main }
```

## Input File Format

`network.txt` uses the following format:

```text
<number-of-nodes>
<from> <to> <capacity>
<from> <to> <capacity>
...
```

For example:

```text
6
0 1 16
0 2 13
1 2 10
1 3 12
2 1 4
2 4 14
3 2 9
3 5 20
4 3 7
4 5 4
```

Rules:

- The first integer is the total number of nodes.
- Nodes use integer IDs from `0` to `n - 1`.
- Each remaining line defines one directed edge.
- Edge capacities must be non-negative.
- Node IDs must be non-negative.
- Node `0` is used as the source.
- Node `n - 1` is used as the sink.

## Changing the Network

To test a different network:

1. Replace the contents of `network.txt`.
2. Keep the first line as the node count.
3. Add one `from to capacity` edge per line.
4. Compile and run the project again.

For example, if the sink should be node `5`, set the node count to `6` and ensure that node `5` is the highest numbered node.

## Understanding the Output

### Augmenting Paths

Each line shows a path used to add flow:

```text
Augmenting path 1: [0 -> 1 -> 4097]
```

The solver adds the bottleneck capacity of that path to the total flow.

### Final Flows

Each original edge is printed in the form:

```text
Edge 0 -> 1 | Flow = 4096 / Capacity = 4096
```

- `Flow` is the amount currently traveling across the edge.
- `Capacity` is the edge's maximum allowed flow.
- Residual reverse edges are not printed as separate final edges.

### Total Maximum Flow

The final line reports the total source-to-sink flow:

```text
Total Maximum Flow from 0 to 4097 = 4097
```

## Algorithm Details

- **Algorithm:** Ford-Fulkerson
- **Search:** Iterative depth-first search using `Stack`
- **Graph representation:** Adjacency list
- **Residual graph:** A reverse edge with initial capacity `0` is paired with every forward edge
- **Source:** Node `0`
- **Sink:** Node `n - 1`
- **Capacity type:** `int`

For `V` vertices and `E` edges, a residual-network search is `O(V + E)`. Each iteration augments one path, so the total complexity depends on the number of augmentations and edge capacities.

## Validation and Error Handling

The application reports errors for:

- A missing `network.txt` file
- A graph with fewer than two nodes
- Invalid integer input
- Missing or malformed input elements
- Unexpected runtime exceptions

The `Edge` constructor also rejects negative node IDs and negative capacities.

## Limitations

- The source and sink are fixed to node `0` and node `n - 1`.
- The input format does not allow custom source or sink IDs.
- Residual and real flows are represented with Java `int` values.
- The stack-based search order can produce a particular set of augmenting paths rather than every possible path layout.
- Very large networks can produce very large console output because every augmenting path and original edge is printed.
