class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int freshOranges = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    //add all the initial rotten oranges
                    q.offer(new int[] { i, j });
                } else if (grid[i][j] == 1) {
                    //get count of fresh oranges to stop BFS once all fresh oranges are rotten
                    freshOranges++;
                }
            }
        }
        int[][] directions = new int[][] { { 0, 1 }, { 0, -1 }, { -1, 0 }, { 1, 0 } };
        int result = 0;
        while (!q.isEmpty() && freshOranges > 0) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] index = q.poll();
                for (int[] dir : directions) {
                    int row = index[0] + dir[0];
                    int col = index[1] + dir[1];
                    if (row >= 0 && row < m && col >= 0 && col < n && grid[row][col] == 1) {
                        //decrement count of fresh oranges
                        freshOranges--;
                        //add in queue
                        q.offer(new int[] { row, col });
                        //mark oranges rotten
                        grid[row][col] = 2;
                    }
                }
            }
            //increment result on every level check
            result++;
        }
        //impossible check
        return freshOranges == 0 ? result : -1;
    }
}