class Solution {
    class Edge{
        int u,v,w;
        Edge(int u,int v,int w){
            this.u=u;
            this.v=v;
            this.w=w;
        }
    }
    class DSU{
        int parent[];
        int size[];
        DSU(int n){
            parent=new int[n];
            size=new int[n];
            for(int i=0;i<n;i++){
                parent[i]=i;
                size[i]=1;
            }
        }
        public int find(int x){
            if(parent[x]==x)
                return x;
            parent[x]=find(parent[x]);
            return parent[x];
        }
        public boolean union(int x,int y){
            int fx=find(x);
            int fy=find(y);
            if(fx==fy)
                return false;
            if(size[fx]<size[fy]){
                parent[fx]=fy;
                size[fy]+=size[fx];
            }
            else{
                parent[fy]=fx;
                size[fx]+=size[fy];
            }
            return true;
        }
    }
    public int minCostConnectPoints(int[][] points) {
        DSU dsu=new DSU(points.length);
        PriorityQueue<Edge>pq=new PriorityQueue<>((a,b)->Integer.compare(a.w,b.w));
        for(int i=0;i<points.length;i++){
            for(int j=i+1;j<points.length;j++){
                int weight=Math.abs(points[i][0]-points[j][0])+
                             Math.abs(points[i][1]-points[j][1]);
                pq.add(new Edge(i,j,weight));

            }
        }int count=0,sum=0;
        while(!pq.isEmpty()&&count<points.length-1){
            Edge e=pq.poll();
            if(dsu.union(e.u,e.v)){
                count++;
                sum+=e.w;
            }
        }
        return sum;
    }
}