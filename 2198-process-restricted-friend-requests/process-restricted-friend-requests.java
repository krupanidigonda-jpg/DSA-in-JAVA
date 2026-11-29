
class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] par = new int[n];
        boolean[] ans = new boolean[requests.length];

        for(int i = 0; i < n; i++) {
            par[i] = i;
        }

        for(int i = 0; i < requests.length; i++) {
            int u = find(par, requests[i][0]);
            int v = find(par, requests[i][1]);

            boolean valid = true;

            if(u != v) {
                for(int[] r : restrictions) {
                    int a = find(par, r[0]);
                    int b = find(par, r[1]);

                    if((a == u && b == v) || (a == v && b == u)) {
                        valid = false;
                        break;
                    }
                }
            }

            if(valid) {
                par[u] = v;
                ans[i] = true;
            }
        }

        return ans;
    }

    public int find(int[] par, int x) {
        if(par[x] != x) {
            par[x] = find(par, par[x]);
        }
        return par[x];
    }
}
