class Solution {
    
    public int minStepsToTarget(int[][] grid, int[] target) {
    
        int m = grid.length;
        int n = grid[0].length;
        int tr = target[0];
        int tc = target[1];
        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[m][n];

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                int mask = grid[r][c];
                boolean entrance = false;
                if (r == 0 && (mask & 1) != 0)
                    entrance = true;
                if (c == n - 1 && (mask & 2) != 0)
                    entrance = true;
                if (r == m - 1 && (mask & 4) != 0)
                    entrance = true;
                if (c == 0 && (mask & 8) != 0)
                    entrance = true;

                if (entrance) {
                    q.offer(new int[]{r, c, 1});
                    vis[r][c] = true;
                }
            }
        }

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        int[] bits = {1, 2, 4, 8};

        while (!q.isEmpty()) {

            int[] cur = q.poll();

            int r = cur[0];
            int c = cur[1];
            int dist = cur[2];

            if (r == tr && c == tc) {
                return dist;
            }

            int mask = grid[r][c];

            for (int d = 0; d < 4; d++) {

                if ((mask & bits[d]) == 0)continue;

                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n)
                    continue;

                if (vis[nr][nc])
                    continue;

                vis[nr][nc] = true;
                q.offer(new int[]{nr, nc, dist + 1});
            }
        }
        return -1;
    }
}