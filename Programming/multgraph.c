#include<stdio.h>
#define INF 9999
#define N 8
int main(){
    int cost[N][N]={
        {0, 2, 1, 3, INF, INF, INF, INF},
        {INF, 0, INF, INF, 2, 3, INF, INF},
        {INF, INF, 0, INF, 6, 7, INF, INF},
        {INF, INF, INF, 0, 6, 8, INF, INF},
        {INF, INF, INF, INF, 0, INF, 6, 4},
        {INF, INF, INF, INF, INF, 0, 2, 5},
        {INF, INF, INF, INF, INF, INF, 0, INF},
        {INF, INF, INF, INF, INF, INF, INF, 0}
    };
    int dist[N];
    int path[N];
    dist[N-1]=0;
    for(int i=N-2;i>=0;i--){
        dist[i]=INF;
        for(int j=i+1;j<N;j++){
            if(cost[i][j] != INF && cost[i][j]+dist[j]<dist[i]){dist[i]=cost[i][j]+dist[j];
            path[i]=j;}
        }
    }
    printf("Minimum cost: %d\n", dist[0]);
    printf("Minimum cost path:");
    int vertex=0;
    while(vertex!=N-1){printf("%d ->",vertex+1);
    vertex=path[vertex];}
    printf("%d\n", N);
    return 0;
}