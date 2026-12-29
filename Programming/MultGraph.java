//multistage graph in java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class MultGraph{
    static final int INF=Integer.MAX_VALUE;
    public static void findShortestPath(int[][] graph){
        int n=graph.length;
        int[] dist=new int[n];
        int[] next=new int[n];
        Arrays.fill(dist, INF);
        Arrays.fill(next, -1);
        dist[n-1]=0;
        for(int i=n;i>=0;i--){
            for(int j=i+1;j<n;j++){
                if(graph[i][j] != INF && dist[j] != INF){
                    if(graph[i][j]+dist[j]<dist[i]){
                        dist[i]=graph[i][j]+dist[j];
                        next[i]=j;
                    }
                }
            }
        }
        System.out.println("Minimum cost Path is("+(n-1)+"):"+dist[0]);
        List<Integer> path=new ArrayList<>();
        int curr=0;
        while(curr != -1){
            path.add(curr);
            curr=next[curr];
        }
        System.out.println("Shortest Path:"+path);
    } 
    public static void main(String[] args){
        int[][] graph= {
            {INF, 1, 2, 5, INF, INF, INF, INF},
            {INF, INF, INF, INF, 4, 11, INF, INF},
            {INF, INF, INF, INF, 9, 5, 16, INF},
            {INF, INF, INF, INF, INF, INF, 2, INF},
            {INF, INF, INF, INF, INF, INF, INF, 18},
            {INF, INF, INF, INF, INF, INF, INF, 13},
            {INF, INF, INF, INF, INF, INF, INF, 2},
            {INF, INF, INF, INF, INF, INF, INF, INF}
        };
        findShortestPath(graph);
    }
}