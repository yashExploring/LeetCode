1class Solution {
2    public int[] maxSlidingWindow(int[] nums, int k) {
3        int n = nums.length;
4        ArrayDeque<Integer> deque = new ArrayDeque<>();
5        int[] res = new int[n-k+1];
6        for(int i=0; i<n; i++) {
7            if(deque.isEmpty()) {
8                deque.add(i+1);
9            } else {
10                while(!deque.isEmpty() && nums[deque.peekLast()-1] <= nums[i]) {
11                    deque.pollLast();
12                }
13                deque.addLast(i+1);
14            }
15
16            if((i+1) >= k) {
17                res[i-k+1] = nums[deque.peekFirst()-1];
18                if(deque.peekFirst()-1 <= i + 1 - k) {
19                    deque.pollFirst();
20                }
21            }
22        }
23        return res;
24    }
25}