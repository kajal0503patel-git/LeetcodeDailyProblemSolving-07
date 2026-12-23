class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        int maxFreq = 0;
        int maxCount = 0; // number of tasks having maxFreq

        for (char task : tasks) {
            int f = ++freq[task - 'A'];

            if (f > maxFreq) {
                maxFreq = f;
                maxCount = 1;
            } else if (f == maxFreq) {
                maxCount++;
            }
        }

        int frameLength = (maxFreq - 1) * (n + 1) + maxCount;
        return Math.max(tasks.length, frameLength);
    }
}