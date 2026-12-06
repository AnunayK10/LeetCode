import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degreeDiff = new HashMap<>(); // outDegree - inDegree

        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            degreeDiff.put(u, degreeDiff.getOrDefault(u, 0) + 1);
            degreeDiff.put(v, degreeDiff.getOrDefault(v, 0) - 1);
        }

        // Determine the valid starting node
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degreeDiff.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // Iterative Hierholzer's algorithm to avoid recursion stack overflow
        List<Integer> nodePath = new ArrayList<>(pairs.length + 1);
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = graph.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                nodePath.add(stack.pop());
            }
        }

        // Reverse the post-order traversal to build the valid pairs
        int n = pairs.length;
        int[][] result = new int[n][2];
        for (int i = 0; i < n; i++) {
            result[i][0] = nodePath.get(n - i);
            result[i][1] = nodePath.get(n - i - 1);
        }

        return result;
    }
}