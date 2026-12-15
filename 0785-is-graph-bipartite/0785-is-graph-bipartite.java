class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        int[] color=new int[n];
        Arrays.fill(color,0);
        Queue<Integer>queue=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(color[i]==0){
                color[i]=1;
                queue.offer(i);
                while(!queue.isEmpty()){
                    int node=queue.poll();
                    for(int adj:graph[node]){
                        if(color[adj]==0){
                            color[adj]=-color[node];
                            queue.offer(adj);
                        }
                        else if(color[adj]==color[node])
                        return false;
                    }
                }
            }
        }
        return true;
    }
}