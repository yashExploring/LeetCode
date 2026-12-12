1class Solution {
2    public int[] minEdgeReversals(int n, int[][] edges) {
3        ArrayList<int[]>[] graph = new ArrayList[n];
4        for(int i=0; i<n; i++) {
5            graph[i] = new ArrayList<>();
6        }
7
8        for(int i=0; i<n-1; i++) {
9            graph[edges[i][0]].add(new int[]{edges[i][1], 0});
10            graph[edges[i][1]].add(new int[]{edges[i][0], 1});
11        }
12
13        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
14        int[] visited = new int[n];
15        int[] cost = new int[n];
16
17        arrayDeque.add(0);
18        visited[0] = 1;
19        int currCost = 0;
20        while(!arrayDeque.isEmpty()) {
21            int top = arrayDeque.poll();
22            for(int[] j : graph[top]) {
23                if(visited[j[0]] == 0) {
24                    currCost += j[1];
25                    visited[j[0]] = 1;
26                    arrayDeque.add(j[0]);
27                }
28            }
29        }
30        cost[0] = currCost;
31
32        arrayDeque.add(0);
33        visited[0] = 0;
34        while(!arrayDeque.isEmpty()) {
35            int top = arrayDeque.poll();
36            for(int[] j : graph[top]) {
37                if(visited[j[0]] == 1) {
38                    visited[j[0]] = 0;
39                    arrayDeque.add(j[0]);
40                    cost[j[0]] = cost[top] + (j[1] == 1 ? -1 : 1);
41                }
42            }
43        }
44        return cost;
45    }
46}