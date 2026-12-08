class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;

        int rows = grid.length;
        int cols = grid[0].length;

        int[][] visited = new int[rows][cols];

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {

                if (grid[row][col] == '1' && visited[row][col] == 0) {
                    count++;
                    dfs(grid, visited, row, col);
                }
            }
        }

        return count;
    }

    private void dfs(char[][] grid, int[][] visited, int row, int col) {

        // Base cases
        if (row < 0 || row >= grid.length ||
            col < 0 || col >= grid[0].length ||
            grid[row][col] == '0' ||
            visited[row][col] == 1) {
            return;
        }

        // Mark current cell as visited
        visited[row][col] = 1;

        // Explore all four directions
        dfs(grid, visited, row, col + 1); // Right
        dfs(grid, visited, row, col - 1); // Left
        dfs(grid, visited, row + 1, col); // Down
        dfs(grid, visited, row - 1, col); // Up
    }
}