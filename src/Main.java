/* 1. all treasures are located exactly at a distance L from the capital
   2. the capital is the S_th city in the city list
   3. a treasure can be located in a place (and the place is either a city or at a point on a road) 
      only if the shortest  distance from the place to the capital along the roads of the country
      equals exactly L.
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
	
	// dijkstra's algorithm
	public static ArrayList<Integer> findShortestPaths(Graph graph, int source, int n, int L, ArrayList<Edge> edges) {
		
		// create min heap
		PriorityQueue<Node> minHeap;
		minHeap = new PriorityQueue<>(Comparator.comparingInt(node -> node.weight));
		minHeap.add(new Node(source, 0));
		
		// set initial distances as infinity
		ArrayList<Integer> dist;
		dist = new ArrayList<>(Collections.nCopies(n, Integer.MAX_VALUE));
		
		// set distance from source to 0
		dist.set(source, 0);
		
		// track vertices for which minimum cost is found
		boolean[] done = new boolean[n]; 
		
		// source is done
		done[source] = true;
		int[] prev = new int[n];
		prev[source] = -1;
		
		// run until min heap is empty
		while(!minHeap.isEmpty()) {
			Node node = minHeap.poll();
			int u = node.vertex;
			
			// go through each edge for vertex u
			for(Edge edge : graph.adjList.get(u)) {
				int v = edge.dest; 
				int weight = edge.weight;
				
				// if not done and new distance is less than recorded distance
				if(!done[v] && (dist.get(u) + weight) < dist.get(v)) {
					dist.set(v, dist.get(u) + weight);
					prev[v] = u;
					minHeap.add(new Node(v, dist.get(v)));
				}
			}
			done[u] = true;
		}
		
		return dist;
	}
  
	// function to find the amount of treasures located on roads
	public static int findRoadTreasures(ArrayList<Edge> edges, int C, int L, ArrayList<Integer> dist) {
	    int treasureCount = 0;
	    boolean[][] counted = new boolean[C][C];

	    // iterate through all edges
	    for (Edge edge : edges) {
	        // get edge variables
	        int u = edge.source;
	        int v = edge.dest;
	        int w = edge.weight;

	        // get each city's distance from the capital
	        int distU = dist.get(u);
	        int distV = dist.get(v);

	        // only do code if the edge hasn't been processed yet and doesn't include cities that have treasure
	        if (!(counted[u][v]) && !(counted[v][u]) && (distU + w) != L && (distV + w) != L) {
	            // if edge not processed, set as processed
	            counted[u][v] = true;
	            counted[v][u] = true;

	            // going from u to v
	            int u_v = 0;

	            // to get treasure's position, subtract L from distU + w
	            // in order to be on the road, L must be more than distU
	            if (L > distU) {
	                u_v = (distU + w) - L;
	            }

	            // going from v to u
	            int v_u = 0;

	            // to get treasure's position, subtract L from w
	            // in order to be on the road, L must be more than distV
	            if (L > distV) {
	                v_u = (distV + w) - L;
	            }

	            // L is between cities u and v, meaning treasure is on the road
	            if (u_v > 0 && u_v <= w) {
	            	
	                // Check if this is the shortest path to the treasure point
	                if (distU + (w - u_v) == L && distV + u_v >= L) {
	                    treasureCount++;
	                }
	            }
	                
	            // L is between cities v and u, meaning treasure is on the road
	            if (v_u > 0 && v_u <= w && w != distV) {
	                u_v = w - u_v;

	                // Check if this is the shortest path to the treasure point
	                if (distV + (w - v_u) == L && distU + v_u >= L) {
	                 	
	                    // Only increment the count if the treasures are not at the same location
	                    if (u_v != v_u) {
	                        treasureCount++;
	                    }
	                }
	            }
	        }
	    }

	    // return count
	    return treasureCount;
	}
	
	public static void main(String[] args) {
		
		// collect input
		Scanner sc = new Scanner(System.in);
		int C = sc.nextInt(); // number of cities
		int R = sc.nextInt(); // number of roads
		int S = sc.nextInt() - 1; // capital city (change to 0-based indexing)
		
		// create edges arraylist and add R edges
		ArrayList<Edge> edges = new ArrayList<>(); 
		for(int i = 0; i < R; i++) {
			int u = sc.nextInt() - 1; // city 1
			int v = sc.nextInt() - 1; // city 2
			int w = sc.nextInt(); // weight/length
			
			edges.add(new Edge(u, v, w));
			edges.add(new Edge(v, u, w));
		}
		
		// get L, the distance from the capital to the places where treasures are lcoated
		int L = sc.nextInt();
		
		// create graph with edges arraylist with C cities
		Graph graph = new Graph(edges, C);
			
		// run dijkstra's algorithm from capital city
		ArrayList<Integer> dist = findShortestPaths(graph, S, C, L, edges);
		
		// find number of cities that have treasures
		int cityCount = 0;
		for(int i = 0; i < C; i++) {
			if(dist.get(i).equals(L)) {
				cityCount++;
			}
		}
		
		int roadCount = findRoadTreasures(edges, C, L, dist);
		
		// print out output
		System.out.println("In city: " + cityCount);
		System.out.println("On the road: " + roadCount);
	
		
	}
	
	
}

// stores a graph edge
class Edge {
	
	// data
	int source;
	int dest;
	int weight;
	
	// constructor
	public Edge(int source, int dest, int weight) {
		this.source = source;
		this.dest = dest;
		this.weight = weight;
	}
}

// stores a heap node
class Node {
	
	// data
	int vertex;
	int weight;
	
	// constructor
	public Node(int vertex, int weight) {
		this.vertex = vertex;
		this.weight = weight;
	}
}

// stores a graph object
class Graph {
	ArrayList<ArrayList<Edge>> adjList = null;
	
	Graph(ArrayList<Edge> edges, int n) {
		adjList = new ArrayList<>();
		
		for(int i = 0; i < n; i++) {
			adjList.add(new ArrayList<>());
		}
		
		for(Edge edge : edges) {
			adjList.get(edge.source).add(edge);
		}
	}
}
