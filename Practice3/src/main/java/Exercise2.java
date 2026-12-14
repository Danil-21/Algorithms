import java.util.Scanner;

public class Exercise2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int s = scanner.nextInt();

        Graph graph = new AdjacencyListGraph(n, false);

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            long w = scanner.nextLong();

            graph.addEdge(u, v, w);
        }

        DijkstraResult result = Dijkstra.search(graph, s);

        int unreachable = 0;

        for (int i = 0; i < n; i++) {
            if (result.isReachable(i)) {
                System.out.print(result.distanceTo(i) + " ");
            } else {
                System.out.print("-1 ");
                unreachable++;
            }
        }

        System.out.println("Unreachable=" + unreachable);
    }
}
