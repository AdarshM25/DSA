import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build graph and calculate degree difference
        for (int[] p : pairs) {
            graph.computeIfAbsent(p[0], key -> new ArrayDeque<>())
                 .add(p[1]);

            degree.merge(p[0], 1, Integer::sum);
            degree.merge(p[1], -1, Integer::sum);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        int n = pairs.length;
        int[][] ans = new int[n][2];
        int index = n - 1;

        // Hierholzer's Algorithm
        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) &&
                !graph.get(node).isEmpty()) {

                stack.push(graph.get(node).poll());

            } else {
                int end = stack.pop();

                if (!stack.isEmpty()) {
                    ans[index][0] = stack.peek();
                    ans[index][1] = end;
                    index--;
                }
            }
        }

        return ans;
    }
}