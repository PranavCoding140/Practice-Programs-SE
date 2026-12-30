//implement 0/1 knapsack in java
public class Knapsack{
    public static int knapsack(int cap, int[] weights, int[] v){
        int n=v.length;
        int[][] dp=new int[n+1][cap+1];
        for(int i=1;i<=n;i++){
            for(int w=1;w<=cap;w++){
                int currW=weights[i-1];
                int currV=v[i-1];
                if(currW<=w){
                    dp[i][w]=Math.max(currV+dp[i-1][w-currW], dp[i-1][w]);
                }
                else{
                    dp[i][w]=dp[i-1][w];
                }
            }
        }
        return dp[n][cap];
    }
    public static void main(String[] args){
        int[] v={60, 100, 120};
        int[] weights={10, 20, 30};
        int cap=50;
        int max=knapsack(cap, weights, v);
        System.out.println("Maximum value:"+max);
    }
}