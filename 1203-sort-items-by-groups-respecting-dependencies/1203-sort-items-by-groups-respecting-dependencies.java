import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[nextGroupId];
        for (int g = 0; g < nextGroupId; g++) {
            groupGraph.add(new ArrayList<>());
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> sortedGroups = topoSort(groupGraph, groupInDegree, nextGroupId);
        if (sortedGroups.size() < nextGroupId) {
            return new int[0];
        }

        List<Integer> sortedItems = topoSort(itemGraph, itemInDegree, n);
        if (sortedItems.size() < n) {
            return new int[0];
        }

        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int g = 0; g < nextGroupId; g++) {
            itemsByGroup.put(g, new ArrayList<>());
        }
        for (int item : sortedItems) {
            itemsByGroup.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            for (int item : itemsByGroup.get(g)) {
                result[idx++] = item;
            }
        }
        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] inDegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : graph.get(node)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }
        return order;
    }
}