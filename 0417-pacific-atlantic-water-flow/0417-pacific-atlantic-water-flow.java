class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> ans = new ArrayList<>();
        int m = heights.length;
        int n = heights[0].length;

        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        for(int i=0; i<m; i++){
            dfs(heights, pacific, i ,0);
            dfs(heights, atlantic, i, n-1);
        }
        for(int j=0; j<n; j++){
            dfs(heights, pacific, 0, j);
            dfs(heights, atlantic, m-1, j);
        }
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(pacific[i][j] && atlantic[i][j]){
                    ans.add(Arrays.asList(i,j));
                }
            }
        }

        return ans;
    }
    private void dfs(int[][] h, boolean[][] visited, int r, int c){
        if(r<0 || c<0 || r>= h.length || c>= h[0].length || visited[r][c]){
            return;
        }
        visited[r][c] = true;

        int[] dr = {-1, 1,0,0};
        int[] dc = {0,0,-1,1};

        for(int i=0; i<4; i++){
            int nr = r + dr[i];
            int nc = c + dc[i];

            if(nr >=0 && nc >= 0 && nr < h.length && nc< h[0].length && h[nr][nc] >= h[r][c]){
                dfs(h, visited, nr, nc);
            }
        }
    }
}