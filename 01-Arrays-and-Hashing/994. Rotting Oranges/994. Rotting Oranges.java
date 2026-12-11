1class Solution {
2    private int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
3
4    private boolean isValid(int x, int y, int n, int m) {
5        return x >= 0 && x <= n-1 && y >= 0 && y <= m-1;
6    }
7    public int orangesRotting(int[][] grid) {
8        int time = 0;
9        int oneCnt = 0;
10        ArrayDeque<int[]> deque = new ArrayDeque<>();
11        int n = grid.length;
12        int m = grid[0].length;
13
14        for(int i=0; i<n; i++) {
15            for(int j=0; j<m; j++) {
16                if(grid[i][j] == 2) {
17                    grid[i][j] = 0;
18                    deque.add(new int[]{i, j});
19                } else if(grid[i][j] == 1) {
20                    oneCnt++;
21                }
22            }
23        }
24
25        if(oneCnt == 0) return oneCnt;
26
27
28        while(!deque.isEmpty()) {
29            int cnt = deque.size();
30            while(cnt>0) {
31                int[] top = deque.poll();
32
33                for(int[] dir : dirs) {
34                    int nX = top[0] + dir[0];
35                    int nY = top[1] + dir[1];
36                    if(isValid(nX, nY, n, m) && grid[nX][nY] == 1) {
37                        grid[nX][nY] = 0;
38                        deque.add(new int[]{nX, nY});
39                        oneCnt--;
40                    }
41                }
42                cnt--;
43            }
44            time++;
45        }
46        
47        if(oneCnt != 0) return -1;
48        return time-1;
49    }
50}