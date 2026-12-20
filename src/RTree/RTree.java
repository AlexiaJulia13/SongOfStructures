package RTree;

import java.util.*;

public class RTree {

    public static Rectangle root;

    public RTree(NodeR[] nodes) {
        if (nodes.length > 0) {
            root = new Rectangle();
            root.addChild(nodes[0]);
            for (int i = 1; i < nodes.length; i++) {
                insertNode(nodes[i]);
            }
        }
    }

    public void insertNode(NodeR node) {
        Rectangle leaf = findRectangleToInsert(root, node);
        leaf.addChild(node);
        leaf.recalculatePerimeter();

        if (leaf.isOverflow()) {
            Rectangle[] splitedRec = leaf.split();
            adjustTree(leaf, splitedRec[0], splitedRec[1]);
        }
    }
    // Find the rectangle whose perimeter increases the least on insertion
    private Rectangle findRectangleToInsert(Rectangle current, NodeR node) {
        while (!current.isLeaf()) {
            Rectangle best = null;
            double minEnlargement = Double.MAX_VALUE;

            for (Figure child : current.getChilds()) {
                if (child instanceof Rectangle rectangle) {
                    double enlargement = rectangle.recalculatePerimeter(node);
                    if (enlargement < minEnlargement) {
                        minEnlargement = enlargement;
                        best = rectangle;
                    }
                }
            }
            current = best;
        }
        return current;
    }

    // Adjust the tree in case of overflow and rectangle splitting.
    private void adjustTree(Rectangle oldRect, Rectangle newRect1, Rectangle newRect2) {
        if (oldRect == root) {
            root = new Rectangle();
            root.addChild(newRect1);
            root.addChild(newRect2);
            newRect1.setFather(root);
            newRect2.setFather(root);
            root.recalculatePerimeter();
        }else {
            Rectangle father = oldRect.getFather();
            father.removeChild(oldRect);
            father.addChild(newRect1);
            father.addChild(newRect2);
            newRect1.setFather(father);
            newRect2.setFather(father);
            father.recalculatePerimeter();

            if (father.isOverflow()) {
                Rectangle[] split = father.split();
                adjustTree(father, split[0], split[1]);
            }
        }
    }



    public List<NodeR> cercaDivisions(int minimRe, int maxRe, int minimG, int maxG){
        List<NodeR> divisions = new LinkedList<NodeR>();
        cercaDivisionsRecursiva(minimRe, maxRe, minimG, maxG, divisions, root);
        return divisions;
    }

    private void cercaDivisionsRecursiva(int minimRe, int maxRe, int minimG, int maxG, List<NodeR> result, Figure figura){
        if (figura instanceof Rectangle){
            // Recursive call
            if (totalmentDins(figura, minimG, minimRe, maxG, maxRe) || parcialmentDins(figura, minimG, minimRe, maxG, maxRe)){
                // If the entire rectangle is inside the search rectangle, both conditions hold
                for (Figure f : ((Rectangle) figura).getChilds()) {
                    cercaDivisionsRecursiva(minimRe, maxRe, minimG, maxG, result, f);
                }
            }
        } else if (figura instanceof NodeR){
            // Check whether to add
            if (((NodeR) figura).battlesWinned >= minimG && ((NodeR) figura).battlesWinned <= maxG &&
                    ((NodeR) figura).battlesPlayed >= minimRe && ((NodeR) figura).battlesPlayed <= maxRe){
                result.add((NodeR) figura);
            }
        }
    }

    public boolean totalmentDins(Figure rectA, int minX, int minY, int maxX, int maxY) {
        return rectA.minX >= minX &&
                rectA.maxX <= maxX &&
                rectA.minY >= minY &&
                rectA.maxY <= maxY;
    }

    public boolean parcialmentDins(Figure rectA, int minX, int minY, int maxX, int maxY) {
        return rectA.maxX >= minX &&
                rectA.minX <= maxX &&
                rectA.maxY >= minY &&
                rectA.minY <= maxY;
    }

    public boolean cercaID(int id, Figure figura, boolean found){
        if (figura instanceof Rectangle){
            //aqui llamada recursiva
                for (Figure f : ((Rectangle) figura).getChilds()) {
                    if (!found) {
                        found = cercaID(id, f, found);
                    }
                }
        } else if (figura instanceof NodeR){
            // Check whether to add
            if (((NodeR) figura).ID == id){
                return true;
            } else {
                return found;
            }
        }
        return found;
    }

    public Queue<NodeR> knn(NodeR punt, int k){
        PriorityQueue<NodeR> lista = new PriorityQueue<>(k, new Comparator<NodeR>() {
            @Override
            public int compare(NodeR n1, NodeR n2) {
                double d1 = n1.calculateDistance(punt);
                double d2 = n2.calculateDistance(punt);
                return Double.compare(d2, d1); // Reverse order: farthest first
            }
        });

        knnRecursive(root, punt, lista, k);
        return lista;
    }

    public void knnRecursive(Figure figura, NodeR punt, Queue<NodeR> lista, int k){
        if (figura instanceof Rectangle) {
            //aqui llamada recursiva
            PriorityQueue<Rectangle> kids = new PriorityQueue<>(k, new Comparator<Rectangle>() {
                @Override
                public int compare(Rectangle r1, Rectangle r2) {
                    double d1 = r1.calculateDistance(punt);
                    double d2 = r2.calculateDistance(punt);
                    return Double.compare(d1, d2); // Closest first
                }
            });
            for (Figure f : ((Rectangle) figura).getChilds()) { // Sort children by distance to the point
                if (f instanceof Rectangle) {
                    kids.add((Rectangle) f);
                } else {
                    knnRecursive(f, punt, lista, k);
                }
            }
            while (!kids.isEmpty()) { // Iterate through children
                Rectangle rect = kids.poll();
                double distancia;
                if (lista.size() < k){ // If we don't have k elements yet, explore
                    distancia = Double.MAX_VALUE;
                } else {
                    distancia = lista.peek().calculateDistance(punt); // If we have k, get the farthest one
                }

                if (rect.calculateDistance(punt) < distancia) { // If rectangle distance is smaller than farthest in list, explore it
                    knnRecursive(rect, punt, lista, k);
                }
            }
        } else if (figura instanceof NodeR) {
            // Check whether to add
            // Must have PvP enabled
            // Distance must improve on current results
            NodeR nodo = (NodeR) figura;
            if (nodo.isPvp()) {
                double distancia = nodo.calculateDistance(punt);

                if (lista.size() < k) { // Insert until we have k elements
                    lista.offer(nodo);
                } else {
                    NodeR farther = lista.peek();
                    if (distancia < farther.calculateDistance(punt)) {
                        lista.poll(); // Remove the farthest
                        lista.offer(nodo); // Add the closer one
                    }
                }
            }


        }
    }


}

