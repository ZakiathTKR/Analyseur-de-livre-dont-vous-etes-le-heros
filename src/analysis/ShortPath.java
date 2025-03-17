package analysis;
import model.*;
import java.util.*;
public class ShortPath{
    Map<Node, Set<Node>> nodeLists;
    Map<Node, Integer> distances;
    Map<Node, Node> predecessors;

    public ShortPath(){
        this.nodeLists = new HashMap<>();
        this.distances = new HashMap<>();
        this.predecessors = new HashMap<>();
    }

    public void addEdges(Node from, Node to){
        this.nodeLists.computeIfAbsent(from, k -> new HashSet<>()).add(to);
        this.nodeLists.computeIfAbsent(to, k -> new HashSet<>()).add(from);
    }

    public void findShortPath(Node start, Node end){
        for(Node node : this.nodeLists.keySet()){
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(start, 0);

        Queue<Node> queue = new LinkedList<>();
        Set<Node> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);

        while(!queue.isEmpty()){
            Node current = queue.poll();
            if(current.equals(end)){
                break;
            }
            for(Node neighbor : nodeLists.getOrDefault(current, new HashSet<>())){
                if(!visited.contains(neighbor)){
                    visited.add(neighbor);
                    distances.put(neighbor, distances.get(current) + 1);
                    predecessors.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
    
    }

    public List<Node> getShortPath(Node target){
        List<Node> path = new LinkedList<>();
        for(Node node = target; node != null; node = predecessors.get(node)){
            path.add(node);
        }
        Collections.reverse(path);
        return path;
    }

    public void printShortPath(Node target){
        List<Node> path = getShortPath(target);
        System.out.println("Le chemin le plus court : " + path);

    }
}
