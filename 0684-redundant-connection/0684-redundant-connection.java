class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n=edges.length;
        boolean[][]graph=new boolean[n+1][n+1];
        for(int[]edge:edges){
            int u=edge[0];
            int v=edge[1];
            boolean[]visited=new boolean[n+1];
            if(hasPath(graph,u,v,visited)){
                return edge;
            }
            graph[u][v]=true;
            graph[v][u]=true;
        }
        return new int[0];
    }
        public boolean hasPath(boolean[][]graph,int src,int dest,boolean[]visited){
            if(src==dest){
                return true;
            }
            visited[src]=true;
            for(int i=1;i<graph.length;i++){
                if(graph[src][i]&&!visited[i]){
                    if(hasPath(graph,i,dest,visited)){
                        return true;
                    }
                }
            }
            return false;
        
    }
}