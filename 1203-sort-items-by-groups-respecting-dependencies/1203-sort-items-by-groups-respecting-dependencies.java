import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign a unique group to each ungrouped item
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = groupId++;
        }

        // 2. Build the two graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        for (int i = 0; i < groupId; i++) groupGraph.add(new ArrayList<>());

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupId];

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // item-level edge: prev -> curr (only matters within the same group)
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                // group-level edge when the groups differ
                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 3. Topological sort on items and on groups
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, groupId);

        // 4. Cycle in either graph -> no solution
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) return new int[0];

        // 5. Bucket the sorted items by their group (keeps item topological order)
        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : itemOrder) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // 6. Output groups in group order, items in item order
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : itemsByGroup.getOrDefault(g, Collections.emptyList())) {
                result[idx++] = item;
            }
        }
        return result;
    }

    // Kahn's algorithm. Returns empty list if a cycle exists.
    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int count) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) queue.offer(next);
            }
        }
        return order.size() == count ? order : new ArrayList<>();
    }
}