import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        try {
            String filename = "network.txt";  

            File file = new File(filename);
            if(!file.exists()) {
                System.err.println("Input file " + filename + " not found!");
                return;
            }

            Graph graph = FlowNetworkParser.parseFile(filename);

            if(graph.n <=1) {
                System.err.println("Error: Graph must have at least 2 nodes.");
                return;
            }

            int source = 0;                
            int sink = graph.n - 1;         

            FordFulkerson solver = new FordFulkerson(graph, source, sink);
             
            solver.run();
            solver.printResults();

        } catch (FileNotFoundException e) {
            System.err.println("Error: Cannot read input file: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("Error: Invalid input format in file: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.err.println("Error: Invalid elements found: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
