class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;

        int rows = grid.length;
        int cols = grid[0].length;

        int[][] visited = new int[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                if (grid[row][col] == 1 && visited[row][col] == 0) {
                    int count = dfs(grid, visited, row, col);
                    maxArea = Math.max(count, maxArea);
                }
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int[][] visited, int row, int col) {

        // Base cases
        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length ||
            grid[row][col] == 0 ||
            visited[row][col] == 1) {
            return 0;
        }

        // Mark current cell as visited
        visited[row][col] = 1;

        // Count current cell and explore all four directions
        return 1 +
            dfs(grid, visited, row, col + 1) +
            dfs(grid, visited, row, col - 1) +
            dfs(grid, visited, row + 1, col) +
            dfs(grid, visited, row - 1, col);
    }
}