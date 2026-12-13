
class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] degree = new int[n+1];

        for(int[] e : trust) {
            int v = e[0];
            int u = e[1];

            degree[v]--;
            degree[u]++;
        }

        for(int i = 1; i <= n; i++) {
            if(degree[i] == n-1) {
                return i;
            }
        }

        return -1;
    }
}
