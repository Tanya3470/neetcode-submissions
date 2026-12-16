class Solution {
    public Map<Integer, Integer> shortestPath(int n, List<List<Integer>> edges, int src) {
    Map<Integer, List<int[]>> adj = new HashMap<>();
    for (int i = 0; i < n; i++) {
        adj.put(i, new ArrayList<>());
    }
    for (List<Integer> edge : edges) {
        int u = edge.get(0);
        int v = edge.get(1);
        int weight = edge.get(2);
        adj.get(u).add(new int[]{v, weight});
    }

    PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b)->     Integer.compare(a[0], b[0]));
    minHeap.offer(new int[]{0, src});

    Map<Integer, Integer> shortest = new HashMap<>();

    while (!minHeap.isEmpty()) {
        int[] curr = minHeap.poll();
        int dist = curr[0];
        int node = curr[1];

        if (shortest.containsKey(node)) {
            continue;
        }
        shortest.put(node, dist);

        for (int[] neighbor : adj.get(node)) {
            int nextNode = neighbor[0];
            int weight = neighbor[1];
            if (!shortest.containsKey(nextNode)) {
                minHeap.offer(new int[]{dist + weight, nextNode});
            }
        }
    }

    for (int i = 0; i < n; i++) {
        shortest.putIfAbsent(i, -1);
    }

    return shortest;

    }
}
          
