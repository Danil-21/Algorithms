import core.Maze;
import core.MazeGenerator;
import graph.BfsResult;
import graph.BreadthFirstSearch;
import graph.MazeGraphAdapter;
import planning.QLearningAgent;
import planning.QLearningResult;
import planning.ValueIteration;
import planning.ValueIterationResult;

import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

//    public static void main(String[] args) {
//        Maze maze = MazeGenerator.generate(10, 10, 777);
//        MazeGraphAdapter mazeGraph = new MazeGraphAdapter(maze);
//        int startId = mazeGraph.idOf(maze.start());
//        int goalId = mazeGraph.idOf(maze.goal());
//        BfsResult result = BreadthFirstSearch.findPath(mazeGraph.graph(), startId, goalId);
//
//        System.out.println("Число вершин графа: " + mazeGraph.graph().vertexCount());
//        if (!result.found()) {
//            System.out.println("Путь до цели не найден.");
//            return;
//        }
//
//        System.out.println("BFS: длина пути = " + result.pathLength()
//                + ", извлечено вершин = " + result.visitedVertices());
//
//        ValueIterationResult planning = new ValueIteration(maze, 0.95, 1e-6, 10_000).solve();
//        System.out.println("Value Iteration: проходов = " + planning.sweeps()
//                + ", обновлений = " + planning.updates()
//                + ", сходимость = " + planning.converged()
//                + ", длина маршрута = " + planning.pathLength());
//
//        QLearningAgent agent = new QLearningAgent(
//                maze, maze.states(), maze.start(),
//                0.5, 0.95, 1.0, 0.995, 0.05, 777L);
//        QLearningResult learning = agent.train(2_000, 300);
//        System.out.println("Q-learning: успешных эпизодов = " + learning.successfulEpisodes()
//                + " / " + learning.episodes()
//                + ", шагов обучения = " + learning.totalSteps()
//                + ", длина жадного маршрута = " + learning.pathLength()
//                + ", epsilon = " + String.format(java.util.Locale.ROOT, "%.3f", agent.epsilon()));
//    }

    public static void main(String[] args) {

        // Размеры лабиринтов
        int[] sizes = {4, 6, 8};

        // Значения seed
        long[] seeds = {50L, 123L, 777L};

        // Параметры Q-learning
        int episodes = 2000;
        int maxSteps = 300;

        System.out.println(
                "size seed BFS_path BFS_visited " +
                        "VI_path VI_sweeps VI_updates VI_converged " +
                        "Q_path Q_steps Q_success"
        );

        // Перебираем размеры лабиринтов
        for (int size : sizes) {

            // Перебираем значения seed
            for (long seed : seeds) {

                // 1. Создание лабиринта
                Maze maze = MazeGenerator.generate(
                        size, size, seed
                );

                // 2. BFS
                MazeGraphAdapter graph =
                        new MazeGraphAdapter(maze);

                BfsResult bfs = BreadthFirstSearch.findPath(
                        graph.graph(),
                        graph.idOf(maze.start()),
                        graph.idOf(maze.goal())
                );

                // 3. Value Iteration
                ValueIterationResult vi =
                        new ValueIteration(
                                maze,
                                0.95,
                                1e-6,
                                10_000
                        ).solve();

                // 4. Q-learning
                QLearningAgent agent = new QLearningAgent(
                        maze,
                        maze.states(),
                        maze.start(),
                        0.5,
                        0.95,
                        1.0,
                        0.995,
                        0.05,
                        seed
                );

                QLearningResult q =
                        agent.train(episodes, maxSteps);

                // 5. Процент успешных эпизодов
                double successPercent =
                        100.0 * q.successfulEpisodes()
                                / q.episodes();

                // 6. Вывод результатов
                System.out.printf(
                        Locale.ROOT,
                        "%dx%d %d %d %d %d %d %d %s %d %d %.2f%%%n",

                        size,
                        size,
                        seed,

                        bfs.pathLength(),
                        bfs.visitedVertices(),

                        vi.pathLength(),
                        vi.sweeps(),
                        vi.updates(),
                        vi.converged(),

                        q.pathLength(),
                        q.totalSteps(),
                        successPercent
                );
            }
        }
    }
}
