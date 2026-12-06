
class Solution {
    Map<Integer, List<Integer>> map = new HashMap<>();
    List<int[]> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            map.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);

            degree.put(p[0], degree.getOrDefault(p[0], 0) + 1);
            degree.put(p[1], degree.getOrDefault(p[1], 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(ans);

        return ans.toArray(new int[ans.size()][]);
    }

    void dfs(int node) {
        List<Integer> list = map.get(node);

        while (list != null && !list.isEmpty()) {
            int next = list.remove(list.size() - 1);
            dfs(next);
            ans.add(new int[]{node, next});
        }
    }
}
