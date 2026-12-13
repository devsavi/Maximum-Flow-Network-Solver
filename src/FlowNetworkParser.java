import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;




class FlowNetworkParser {
    public static Graph parseFile(String filename) throws FileNotFoundException, InputMismatchException {
        File file = new File(filename);
        if(!file.exists()) {
            throw new FileNotFoundException("File not found " + filename);
        }

        Scanner sc = new Scanner(file);

         
        int n = sc.nextInt();
        Graph g = new Graph(n);

         
        while (sc.hasNextInt()) {
            int from = sc.nextInt();
            int to = sc.nextInt();
            int capacity = sc.nextInt();
            g.addEdge(from, to, capacity);
        }

        sc.close();
        return g;
    }
}

