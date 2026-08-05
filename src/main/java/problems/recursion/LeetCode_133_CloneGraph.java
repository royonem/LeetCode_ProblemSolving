package problems.recursion;

import tools.Node;

import java.util.*;

/*
Given a reference of a node in a connected undirected graph.
Return a deep copy (clone) of the graph.
Each node in the graph contains a value (int) and a list (List[Node]) of its neighbors.
*/
/*
Thought Process:
I basically knew right away this one was another recursion problem.
So I actually kind of did a lot on my own this time. I needed some agent assistance to kind of put it together,
but I was involved in most of the process leading up to it.
I still need more work and practice, but I'm slowly starting to understand the concept a tad more.
 */
public class LeetCode_133_CloneGraph {
    // Complexity: Time: O(n + e) Space: O(n)
    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        Map<Node, Node> visitedNodes = new HashMap<>();
        return cloneGraphLogic(node, visitedNodes);
    }

    public static Node cloneGraphLogic(Node node, Map<Node, Node> visitedNodes) {
        if (visitedNodes.containsKey(node)) {
            return visitedNodes.get(node);
        }

        ArrayList<Node> cloneNeighbors = new ArrayList<>();
        Node clone = new Node(node.val, cloneNeighbors);
        visitedNodes.put(node, clone);

        if (node.neighbors != null) {
            for (Node neighbor : node.neighbors) {
                if (visitedNodes.containsKey(neighbor)) {
                    cloneNeighbors.add(visitedNodes.get(neighbor));
                } else {
                    Node clonedNeighbor = cloneGraphLogic(neighbor, visitedNodes);
                    clone.neighbors.add(clonedNeighbor);
                }
            }
        }
        return clone;
    }

    public static Node cloneGraphLogicOriginal(Node node, List<Integer> visitedNodes) {
        Node clone = new Node(node.val);
        visitedNodes.add(node.val);

        if (node.neighbors != null) {
            for (Node neighbor : node.neighbors) {
                if (!visitedNodes.contains(neighbor.val)) {
                    return cloneGraphLogicOriginal(neighbor, visitedNodes);
                }
            }
        }
        return clone;
    }
}
