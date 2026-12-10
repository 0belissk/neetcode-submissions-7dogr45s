/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        HashMap<Node, Node> visited = new HashMap<>();

        return dfs(node, visited);
    }

    private Node dfs(Node node, HashMap<Node, Node> visited) {

        // Base case: empty node
        if (node == null) {
            return null;
        }

        // Base case: already visited
        if (visited.containsKey(node)) {
            return visited.get(node);
        }

        // Create a copy of the current node
        Node copy = new Node(node.val);

        // Store the original node and its copy
        visited.put(node, copy);

        // Recursively clone each neighbor
        for (Node neighbor : node.neighbors) {
            copy.neighbors.add(dfs(neighbor, visited));
        }

        return copy;
    }
}