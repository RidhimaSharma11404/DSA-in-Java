class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int[] indegree = new int[numCourses];

        ArrayList<Integer>[] graph = new ArrayList[numCourses];

        for (int i = 0; i < numCourses; i++) {
            graph[i] = new ArrayList<>();
        }

        // Build graph
        for (int[] edge : prerequisites) {

            int u = edge[1];
            int v = edge[0];

            graph[u].add(v);
            indegree[v]++;
        }

        Queue<Integer> q = new LinkedList<>();

        // Add nodes with 0 indegree
        for (int i = 0; i < numCourses; i++) {

            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        int count = 0;

        while (!q.isEmpty()) {

            int node = q.poll();
            count++;

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return count == numCourses;
    }
}