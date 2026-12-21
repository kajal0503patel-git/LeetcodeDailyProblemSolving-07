import java.util.LinkedList;
import java.util.Queue;

class RecentCounter {

    private Queue<Integer> queue;

    public RecentCounter() {
        queue = new LinkedList<>();
    }

    public int ping(int t) {
        // Add the new request
        queue.offer(t);

        // Remove all requests older than t - 3000
        while (queue.peek() < t - 3000) {
            queue.poll();
        }

        // Remaining requests are all within [t - 3000, t]
        return queue.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */