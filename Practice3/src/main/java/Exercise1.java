import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Exercise1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int s = scanner.nextInt();
        String mode = scanner.next();

        Graph graph = new AdjacencyListGraph(n, false);

        int[][] edges = new int[m][2];

        for (int i = 0; i < m; i++) {
            edges[i][0] = scanner.nextInt();
            edges[i][1] = scanner.nextInt();
        }

        for (int i = m - 1; i >= 0; i--) {
            graph.addEdge(edges[i][0], edges[i][1], 1);
        }

        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        List<Integer> order = new ArrayList<>();
        long[] checkedEdges = {0};

        if (mode.equals("A")) {
            dfs(graph, s, parent, order, checkedEdges);
        } else if (mode.equals("B")) {
            bfs(graph, s, parent, order, checkedEdges);
        } else {
            throw new IllegalArgumentException("Есть только A и B");
        }

        System.out.print("Order=");

        for (int v : order) {
            System.out.print(v + " ");
        }

        System.out.print("Parent=");

        for (int i = 0; i < n; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(parent[i]);
        }

        System.out.println();
        System.out.println("Проверенные ребра: " + checkedEdges[0]);
    }

    public static void bfs(Graph graph, int start,
                           int[] parent, List<Integer> order,
                           long[] checkedEdges) {

        boolean[] visited = new boolean[graph.vertexCount()];
        Queue queue = new Queue();

        queue.enqueue(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int v = queue.dequeue();
            order.add(v);

            graph.forEachOutgoing(v, (to, weight) -> {
                checkedEdges[0]++;

                if (!visited[to]) {
                    visited[to] = true;
                    parent[to] = v;
                    queue.enqueue(to);
                }
            });
        }
    }

    public static void dfs(Graph graph, int start,
                           int[] parent, List<Integer> order,
                           long[] checkedEdges) {

        boolean[] visited = new boolean[graph.vertexCount()];
        Stack stack = new Stack();

        stack.push(start);

        while (!stack.isEmpty()) {
            int v = stack.pop();

            if (visited[v]) {
                continue;
            }

            visited[v] = true;
            order.add(v);

            graph.forEachOutgoing(v, (to, weight) -> {
                checkedEdges[0]++;

                if (!visited[to]) {
                    parent[to] = v;
                    stack.push(to);
                }
            });
        }
    }
}
