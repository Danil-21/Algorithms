import java.util.*;

public class Exercise4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();

        Graph graph = new AdjacencyListGraph(n, true);

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();

            graph.addEdge(u, v, 1);
        }

        TopologicalSortResult result =
                TopologicalSort.sort(graph);

        if (result.acyclic()) {
            List<Integer> order = result.order();

            for (int i = 0; i < order.size(); i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(order.get(i));
            }

        } else {
            List<Integer> cycle = findCycle(graph);

            System.out.print("CYCLE");

            for (int v : cycle) {
                System.out.print(" " + v);
            }
        }

        System.out.println();
    }

    private static List<Integer> findCycle(Graph graph) {
        int n = graph.vertexCount();

        int[] state = new int[n];
        int[] parent = new int[n];

        Arrays.fill(parent, -1);

        List<Integer> cycle = new ArrayList<>();

        for (int v = 0; v < n && cycle.isEmpty(); v++) {
            if (state[v] == 0) {
                dfs(graph, v, state, parent, cycle);
            }
        }

        return cycle;
    }

    private static void dfs(Graph graph, int v,
                            int[] state, int[] parent,
                            List<Integer> cycle) {

        state[v] = 1;

        graph.forEachOutgoing(v, (to, weight) -> {

            if (!cycle.isEmpty()) return;

            if (state[to] == 0) {
                parent[to] = v;

                dfs(graph, to, state, parent, cycle);

            } else if (state[to] == 1) {

                for (int current = v; current != to;
                     current = parent[current]) {

                    cycle.add(current);
                }

                cycle.add(to);
                Collections.reverse(cycle);
                cycle.add(to);
            }
        });

        if (cycle.isEmpty()) state[v] = 2;
    }
}
