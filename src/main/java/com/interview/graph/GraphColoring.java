package com.interview.graph;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Greedy graph coloring demos:
 * <ul>
 * <li>{@link #WelshPowell()} - visit vertices in decreasing degree order; each round picks one new color and
 * gives it to every remaining vertex that has no neighbor with that color.</li>
 * <li>{@link #colorGraph()} - basic greedy: give each vertex the first color not used by its neighbors.</li>
 * </ul>
 * Time complexity - O(V^2 + E) for Welsh Powell, O(V + E) for basic greedy (times the number of colors).
 *
 * http://www.geeksforgeeks.org/graph-coloring-set-2-greedy-algorithm/
 */
public class GraphColoring {

    public void WelshPowell(){
        
        Graph<Integer> graph = new Graph<>(false);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(1, 4);
        graph.addEdge(4, 6);
        graph.addEdge(1, 7);
        graph.addEdge(1, 8);
        graph.addEdge(2, 9);
        graph.addEdge(1, 3);
        graph.addEdge(3, 4);
        graph.addEdge(2,4);
        graph.addEdge(3, 7);
        graph.addEdge(2, 7);

        //vertices in decreasing order of degree
        List<Vertex<Integer>> sortedVertices = new ArrayList<>(graph.getAllVertex());
        sortedVertices.sort(new ComparatorVertex());

        Map<Long,String> assignedColor = new HashMap<>();
        Map<Long,String> finalAssignedColor = new HashMap<>();

        Map<String,Boolean> colorsUsed = new TreeMap<>();
        colorsUsed.put("Green", false);
        colorsUsed.put("Blue", false);
        colorsUsed.put("Red", false);
        colorsUsed.put("Yellow", false);
        colorsUsed.put("Orange",false);

        Set<Vertex<Integer>> removeSet = new HashSet<>();
        while(sortedVertices.size() != removeSet.size()){
            //the color handed out in this round
            String color = getUnusedColor(colorsUsed);

            for(Vertex<Integer> v : sortedVertices){
                if(removeSet.contains(v)){
                    continue;
                }
                //assignedColor only holds vertices colored in this round, i.e. with the current color
                if(allAdjacentUnColored(v.getAdjacentVertexes(),assignedColor)){
                    assignedColor.put(v.getId(), color);
                    removeSet.add(v);
                    finalAssignedColor.put(v.getId(), color);
                }
            }
            colorsUsed.remove(color);
            assignedColor.clear();
        }
        
        System.out.println(finalAssignedColor);
    }
    
    public void colorGraph(){
        
        Graph<Integer> graph = new Graph<>(false);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(1, 4);
        graph.addEdge(4, 6);
        graph.addEdge(1, 7);
        graph.addEdge(1, 8);
        graph.addEdge(2, 9);
        graph.addEdge(1, 3);
        graph.addEdge(3, 4);
        graph.addEdge(2,4);
        graph.addEdge(3,7);

        Map<String,Boolean> colorsUsed = new TreeMap<>();
        colorsUsed.put("Green", false);
        colorsUsed.put("Blue", false);
        colorsUsed.put("Red", false);
        colorsUsed.put("Yellow", false);
        
        Map<Long,String> colorsAssigned = new HashMap<>();

        for(Vertex<Integer> v : graph.getAllVertex()){
            //mark colors of already colored neighbors as used
            for(Vertex<Integer> adjacentVertex : v.getAdjacentVertexes()){
                String color = colorsAssigned.get(adjacentVertex.getId());
                if(color != null){
                    colorsUsed.put(color, true);
                }
            }
            String color = getUnusedColor(colorsUsed);
            colorsAssigned.put(v.getId(), color);
            resetColor(colorsUsed);
        }
        
        System.out.println(colorsAssigned);
    }
    
    private String getUnusedColor(Map<String,Boolean> colorsUsed){
        for(Map.Entry<String,Boolean> entry : colorsUsed.entrySet()){
            if(!entry.getValue()){
                return entry.getKey();
            }
        }
        throw new IllegalStateException("Not enough colors to color the graph");
    }

    private void resetColor(Map<String,Boolean> colorsUsed){
        colorsUsed.replaceAll((color, used) -> false);
    }

    private boolean allAdjacentUnColored(Collection<Vertex<Integer>> vertexes, Map<Long,String> colorsAssigned){
        for(Vertex<Integer> vertex : vertexes){
            if(colorsAssigned.containsKey(vertex.getId())){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        GraphColoring graphColoring = new GraphColoring();
        graphColoring.WelshPowell();
        graphColoring.colorGraph();
    }
}


/**
 * Orders vertices by decreasing degree.
 */
class ComparatorVertex implements Comparator<Vertex<Integer>>{

    @Override
    public int compare(Vertex<Integer> o1, Vertex<Integer> o2) {
        return Integer.compare(o2.getDegree(), o1.getDegree());
    }
}
