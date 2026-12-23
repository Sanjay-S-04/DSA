class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] dist = new int[n][n];
        int INF = 100000;

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }

        for(int i = 0 ; i < edges.length ; i++)
        {
            int u = edges[i][0] ;
            int v = edges[i][1] ;
            int wt = edges[i][2] ;
            if(wt > distanceThreshold ) continue ;
            dist[u][v] = wt ;
            dist[v][u] = wt ;
        }
        
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {

                if (dist[i][k] > distanceThreshold) continue;

                for (int j = 0; j < n; j++) {

                   if (dist[k][j] > distanceThreshold) continue;

                    int newDist = dist[i][k] + dist[k][j];

                    if (newDist <= distanceThreshold &&
                        newDist < dist[i][j]) {

                        dist[i][j] = newDist;
                    }
                }
            }
        }

        int q = n ;
        int p = 0 ;
        for(int i = 0 ; i < n ; i++)
        {
            int l = 0 ;
            for(int j = 0 ; j < n ; j++)
            {
                if(dist[i][j] <= distanceThreshold && i != j ) l++ ;

                if(l > q) break ;
            }            
            if(q >= l )
            {
                q = l ;
                p = i ;
            }
        }
        return p ;
    }
}