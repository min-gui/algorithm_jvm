package ch12;

public class No_35_NumberOfIslands {


    //https://leetcode.com/problems/number-of-islands
    static void main() {
        char[][] grid = {
                {1, 1, 1, 1, 0},
                {1, 1, 0, 1, 0},
                {1, 1, 0, 0, 0},
                {0, 0, 0, 0, 1}};
        int width = grid[0].length;
        int height = grid.length;
        // 탐색 확인용
        int cnt = 0;
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                if (grid[j][i] == 1) {
                    dfs(grid, i, j);
                    cnt++;
                }
            }
        }
        System.out.println(cnt);
    }

    //1. 1일 있는지 모두 탐색 한다.
    public static void dfs(char[][] grid, int curX, int curY) {
        grid[curY][curX] = 0;
        //동서남북 방향 탐색.
        int[] xList = {-1, 0, 1, 0};
        int[] yList = {0, 1, 0, -1};

        int width = grid[0].length;
        int height = grid.length;

        // 4방향으로 움직인다.
        for (int i = 0; i < 4; i++) {
            int x = xList[i] + curX;
            int y = yList[i] + curY;
            //추후 제약 조건 생각 우선은 방향 갈 생각만 하자

            if (x >= 0 && x < width && y >= 0 && y < height && grid[y][x] == 1) {

                dfs(grid, x, y);
            }
        }
    }
}
