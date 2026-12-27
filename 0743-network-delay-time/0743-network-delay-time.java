class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();

        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] t : times){
            adj.get(t[0]).add(new int[]{t[1], t[2]});
        }
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[1], b[1]));
        pq.offer(new int[]{k,0});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int node = curr[0];
            int time = curr[1];

            if(time > dist[node]) continue;
            for(int[] next : adj.get(node)){
                int v = next[0];
                int w = next[1];

                if(time + w < dist[v]){
                    dist[v] = time + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }
        int ans = 0;
        for(int i=1; i<= n; i++){
            if(dist[i] == Integer.MAX_VALUE)  return -1;
            ans  = Math.max(ans, dist[i]);
        }
        return ans;
    }
}