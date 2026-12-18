class Solution {
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        List<List<Integer>> reports = new ArrayList<>();
        for (int i = 0; i < n; i++) reports.add(new ArrayList<>());
        for (int i = 0; i < n; i++)
            if (manager[i] != -1) reports.get(manager[i]).add(i);

        int[] time = new int[n];                
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(headID);
        int answer = 0;
        while (!queue.isEmpty()) {
            int boss = queue.poll();
            answer = Math.max(answer, time[boss]);
            for (int e : reports.get(boss)) {
                time[e] = time[boss] + informTime[boss];
                queue.add(e);
            }
        }
        return answer;
    }
}