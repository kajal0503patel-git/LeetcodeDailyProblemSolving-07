class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;

        // long, because sums can reach 10^10
        long[] P = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
        }

        Deque<Integer> dq = new ArrayDeque<>();
        int best = n + 1;

        for (int j = 0; j <= n; j++) {
            // Rule 1: valid subarray found, try to record a shorter length
            while (!dq.isEmpty() && P[j] - P[dq.peekFirst()] >= k) {
                best = Math.min(best, j - dq.pollFirst());
            }
            // Rule 2: remove starts that are worse than j
            while (!dq.isEmpty() && P[dq.peekLast()] >= P[j]) {
                dq.pollLast();
            }
            dq.addLast(j);
        }

        return best <= n ? best : -1;
    }
}