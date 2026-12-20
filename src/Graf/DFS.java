package Graf;

import java.util.ArrayList;
import java.util.Stack;

public class DFS {
    public Graf graf;

    public DFS() {}
    // Feature 1: regional settlements.

    /*
     * DFS implementation. Finds the largest group of connected vertices belonging to the same faction.
     */
    public ArrayList<Vertex> DFS (Graf graf){
        this.graf = graf;
        graf.unvisitVertexsFromGraph(); // Reset all vertices as unvisited.
        ArrayList<Vertex> biggestVertexConnection = new ArrayList<>(); // Stores the largest number of vertices for that faction.
        for(int i = 0; i < graf.vertexs.length; i++) { // Iterate through all vertices in the array.
            if (graf.vertexs[i] != null) {
                if (!graf.vertexs[i].visited) { // If the vertex has not been visited yet.
                    ArrayList<Vertex> actualVertexConnection = DFS(0); // Returns list of connected vertices belonging to the same faction.
                    if (biggestVertexConnection.size() < actualVertexConnection.size()) {
                        biggestVertexConnection = actualVertexConnection; // Keep the larger explored region.
                    }
                }
            }
        }
        return biggestVertexConnection;
    }

    /*
     * DFS algorithm.
     */
    private ArrayList<Vertex> DFS (int pos){
        ArrayList<Vertex> vertex = new ArrayList<>();
        Stack<Vertex> stack = new Stack<>();

        stack.push(graf.vertexs[pos]);
        graf.vertexs[pos].visited = true;

        while(!stack.isEmpty()){
            Vertex v = stack.pop();
            vertex.add(v); // After exploring adjacent nodes, pop from stack and add to the list.
            ArrayList<Vertex> successors = graf.findAllAdjacentsFromId(v.id);
            for(Vertex s : successors){
                if(!s.visited){
                    stack.push(s); // Find successors with the same faction and push onto the stack.
                    s.visited = true; // Mark them as visited.
                }
            }
        }
        return vertex;
    }

// End of regional settlements functions
}
