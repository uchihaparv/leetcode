
class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        int[] d = new int[n];

        for(List<Integer> e : edges) {
            int v = e.get(0);
            int u = e.get(1);

            d[u]++;
        }

        List<Integer> ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            if(d[i] == 0) ans.add(i);
        }

        return ans;
    }
}
