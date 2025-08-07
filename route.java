import java.util.*;
class Edge {
    int to;
    int weight;
    Edge(int to, int weight) {
        this.to = to;
        this.weight = weight;
    }
}
class Graph {
    int V;
    List<List<Edge>> adj;
    Graph(int V) {
        this.V = V;
        adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }
    void addEdge(int u, int v, int w) {
        adj.get(u).add(new Edge(v, w));
        adj.get(v).add(new Edge(u, w)); // Undirected graph
    }
    void updateTraffic(int u, int v, int newWeight) {
        for (Edge e : adj.get(u)) {
            if (e.to == v) {
                e.weight = newWeight;
                break;
            }
        }
        for (Edge e : adj.get(v)) {
            if (e.to == u) {
                e.weight = newWeight;
                break;
            }
        }
    }
    int[] dijkstra(int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});
        while (!pq.isEmpty()) {
            int[] node = pq.poll();
            int u = node[0];
            int d = node[1];
            if (d > dist[u]) continue;
            for (Edge edge : adj.get(u)) {
                int v = edge.to;
                int weight = edge.weight;
                if (dist[v] > dist[u] + weight) {
                    dist[v] = dist[u] + weight;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }
        return dist;
    }
}
public class RealTimeTrafficRouter {
    public static void main(String[] args) {
        int V = 6;
        Graph g = new Graph(V);
        g.addEdge(0, 1, 4);
        g.addEdge(0, 2, 2);
        g.addEdge(1, 2, 5);
        g.addEdge(1, 3, 10);
        g.addEdge(2, 4, 3);
        g.addEdge(4, 3, 4);
        g.addEdge(3, 5, 11);
        System.out.println("Initial shortest distances from node 0:");
        printDistances(g.dijkstra(0));
        System.out.println("\nTraffic congestion on edge (2,4), updating weight to 10...");
        g.updateTraffic(2, 4, 10);
        System.out.println("Updated shortest distances from node 0:");
        printDistances(g.dijkstra(0));
    }
    public static void printDistances(int[] dist) {
        for (int i = 0; i < dist.length; i++) {
            System.out.println("Node 0 to Node " + i + ": " + dist[i]);
        }
    }
}
