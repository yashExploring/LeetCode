1class Solution {
2    public int minReorder(int n, int[][] connections) {
3        ArrayList<Integer[]>[] graph = new ArrayList[n];
4        for(int i=0; i<n; i++) {
5            graph[i] = new ArrayList<>();
6        }
7
8        for(int[] edge : connections) {
9            graph[edge[0]].add(new Integer[]{edge[1], 1});
10            graph[edge[1]].add(new Integer[]{edge[0], 0});
11        }
12
13        int[] visited = new int[n];
14        Queue<Integer> q = new LinkedList<>();
15        q.add(0);
16        visited[0] = 1;
17        int cost = 0;
18        while(!q.isEmpty()) {
19            int top = q.poll();
20            for(Integer[] x : graph[top]) {
21                if(visited[x[0]] == 0) {
22                    cost += x[1];
23                    q.add(x[0]);
24                    visited[x[0]] = 1;
25                }
26            }
27        }
28        return cost;
29    }
30}