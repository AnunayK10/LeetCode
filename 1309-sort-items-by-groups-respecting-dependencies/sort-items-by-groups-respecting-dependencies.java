class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to ungrouped items (-1)
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // 2. Initialize adjacency lists and in-degree arrays for items and groups
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>(groupId);
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // 3. Build both graphs from beforeItems
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 4. Topologically sort both groups and items
        List<Integer> sortedGroups = topologicalSort(groupGraph, groupIndegree, groupId);
        List<Integer> sortedItems = topologicalSort(itemGraph, itemIndegree, n);

        // If either graph contains a cycle, no valid ordering exists
        if (sortedGroups.isEmpty() || sortedItems.isEmpty()) {
            return new int[0];
        }

        // 5. Bucket sorted items into their respective groups
        List<List<Integer>> groupedItems = new ArrayList<>(groupId);
        for (int i = 0; i < groupId; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            groupedItems.get(group[item]).add(item);
        }

        // 6. Assemble final result respecting group order
        int[] result = new int[n];
        int idx = 0;
        for (int grp : sortedGroups) {
            for (int item : groupedItems.get(grp)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree, int count) {
        List<Integer> order = new ArrayList<>(count);
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : graph.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == count ? order : Collections.emptyList();
    }
}