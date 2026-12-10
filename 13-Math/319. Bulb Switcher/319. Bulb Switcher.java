1class Solution {
2    public int bulbSwitch(int n) {
3        if(n == 0) return 0;
4
5        int cnt = 0;
6        int i=1;
7        while(i*i<=n) {
8            cnt++;
9            i++;
10        }
11
12        return cnt;
13    }
14}