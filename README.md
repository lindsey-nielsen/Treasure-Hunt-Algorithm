# Treasure Hunt Algorithm
This project implements a solution for the **treasure hunt problem**, where treasures are located exactly at a distance L from the capital city in a graph of cities and roads. Treasures can be in a city or on a road, depending on whether the shortest distance from the capital equals exactly L.

# Approach
The solution is built using **Dijkstra's Algorithm** to compute shortest paths from the capital to all other cities.
## Steps
1. Shortest Paths: Compute the shortest distance from the capital to each city using Dijkstra's algorithm.
2. Treasure in Cities: Count cities whose distance from the capital equals L.
3. Treasure on Roads: For each road, check if a point along the road lies at distance L.

# Input Format
C R S

u1 v1 w1

u2 v2 w2

...

uR vR wR

L

- C = number of cities
- R = number of roads
- S = capital city
- Each road connects ui and vi with weight wi
- L = treasure distance from capital

# Output Format
In city: N1
On the road: N2
- N1 = number of treasures
- N2 = number of treasures

# Compiling and Running
javac src/Main.java
java Main < test/test_1.txt


