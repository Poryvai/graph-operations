package app;

import java.util.*;
import java.util.stream.Collectors;

public class Graph {

    private Map<Integer, List<Integer>> adjacencyMap;

    public Graph(){
        this.adjacencyMap = new HashMap<>();
    }

    public static void main(String[] args) {
        Graph graph = new Graph();

        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);
        graph.addVertex(5);

        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 1);
        graph.addEdge(1, 3);

        graph.printGraph();

        System.out.println("\nDoes vertex 3 exist? " + graph.hasVertex(3));
        System.out.println("Does vertex 99 exist? " + graph.hasVertex(99));

        System.out.println("\nDoes edge 1--2 exist? " + graph.hasEdge(1, 2));
        System.out.println("Does edge 2--4 exist? " + graph.hasEdge(2, 4));

        graph.removeEdge(1, 2);
        System.out.println("Does edge 1--2 exist after removal? " + graph.hasEdge(1, 2));

        graph.removeEdge(2, 4);

        graph.printGraph();

        graph.removeVertex(3);

        System.out.println("\nDoes vertex 3 exist after removal? " + graph.hasVertex(3));

        System.out.println("\nDoes edge 2--3 exist? " + graph.hasEdge(2, 3));
        System.out.println("Does edge 4--3 exist? " + graph.hasEdge(4, 3));
        System.out.println("Does edge 1--3 exist? " + graph.hasEdge(1, 3));

        graph.removeVertex(99);

        graph.printGraph();
    }

    public void addVertex(int vertex){
        if(!adjacencyMap.containsKey(vertex)){
            adjacencyMap.put(vertex, new ArrayList<>());
        }
    }

    public void addEdge(int source, int destination){
        addVertex(source);
        addVertex(destination);

        adjacencyMap.get(source).add(destination);
        adjacencyMap.get(destination).add(source);
    }

    public void removeVertex(int vertex){
        if (!adjacencyMap.containsKey(vertex)){
            System.out.println("\nCannot remove. Vertex " + vertex + " does not exist.\n");
            return;
        }
        for (List<Integer> neighbors : adjacencyMap.values()) {
            neighbors.remove((Integer) vertex);
        }

        adjacencyMap.remove(vertex);
        System.out.println("\nVertex removed: " + vertex + " and all associated edges.");
    }

    public void removeEdge(int source, int destination){
        if (!hasVertex(source) || !hasVertex(destination)) {
            System.out.println("Cannot remove edge");
            return;
        }

        boolean removedSource = adjacencyMap.get(source).remove((Integer) destination);
        boolean removeDestination = adjacencyMap.get(destination).remove((Integer) source);

        if (removedSource && removeDestination) {
            System.out.println("\nEdge removed: " + source + " " + destination);
        } else {
            System.out.println("\nEdge " + source + " " + destination + " does not exist.");
        }
    }

    public boolean hasVertex(int vertex){
        return adjacencyMap.containsKey(vertex);
    }

    public boolean hasEdge(int source, int destination){
        if (!hasVertex(source)) {
            return false;
        }
        return adjacencyMap.get(source).contains(destination);
    }

    public void printGraph(){
        for (Map.Entry<Integer, List<Integer>> entry : adjacencyMap.entrySet()) {
            System.out.print("Vertex " + entry.getKey() + " connected to: [");
            String neighbors = entry.getValue().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            System.out.println(neighbors + "]");
        }
    }
}
