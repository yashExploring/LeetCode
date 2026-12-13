1class Solution {
2    public int networkDelayTime(int[][] times, int n, int k) {
3        ArrayList<int[]>[] arList = new ArrayList[n+1];
4
5        for(int i=0; i<=n; i++) {
6            arList[i] = new ArrayList<>();
7        }
8
9        int l = times.length;
10        for(int[] edge: times) {
11            arList[edge[0]].add(new int[]{edge[1], edge[2]});
12        }
13
14        PriorityQueue<long[]> pq = new PriorityQueue<>(new Comparator<long[]>() {
15            @Override
16            public int compare(long[] longs, long[] t1) {
17                return Long.compare(longs[1], t1[1]);
18            }
19        });
20
21        long[] distance = new long[n+1];
22        Arrays.fill(distance, Long.MAX_VALUE);
23
24        pq.add(new long[]{(long)k, 0});
25        distance[k] = 0;
26
27        while(!pq.isEmpty()) {
28            long[] top = pq.poll();
29            if(distance[(int)top[0]] < top[1]) continue;
30
31            distance[(int)top[0]] = top[1];
32
33            for(int[] edge : arList[(int)top[0]]) {
34                if(edge[1] + top[1] < distance[edge[0]]) {
35                    distance[edge[0]] = edge[1] + top[1];
36                    pq.add(new long[]{edge[0], distance[edge[0]]});
37
38                }
39            }
40        }
41
42        long max = 0;
43        for(int i=1; i<=n; i++) {
44            if(distance[i] == Long.MAX_VALUE) return -1;
45            max = Math.max(max, distance[i]);
46        }
47        return (int) max;
48    }
49}