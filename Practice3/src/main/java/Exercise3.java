import java.util.Scanner;

public class Exercise3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        EdgeListGraph graph = new EdgeListGraph(n, false);

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            long w = scanner.nextLong();

            graph.addEdge(u, v, w);
        }

        MinimumSpanningForest result =
                Kruskal.minimumSpanningForest(graph);

        if (!result.isSpanningTree()) {
            System.out.println("Граф несвязный");
            return;
        }

        long maxSelected = Long.MIN_VALUE;

        for (WeightedEdge edge : result.edges()) {
            maxSelected = Math.max(
                    maxSelected, edge.weight()
            );
        }

        if (result.edges().isEmpty()) {
            maxSelected = 0;
        }

        System.out.println("maxSelected=" + maxSelected);
    }
}
