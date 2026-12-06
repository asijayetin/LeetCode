class Solution {
    public int findCircleNum(int[][] connected) {
        int n=connected.length;
        int count=0;
        Queue<Integer> q=new LinkedList<>();
        boolean[] visited=new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;
                bfs(i,connected,visited,q);
            }
        }
        return count;
    }
    public void bfs(int node,int[][] connected,boolean[] visited,Queue<Integer> q){
        visited[node]=true;
        q.add(node);
        while(q.size()>0){
            int front=q.remove();
            for(int j=0;j<connected.length;j++){
                if(connected[front][j]==1 && !visited[j]){
                    q.add(j);
                    visited[j]=true;
                }
            }
        }
    }
}