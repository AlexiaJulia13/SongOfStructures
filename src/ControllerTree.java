import Tree.*;

import java.util.*;

import static Tree.Tree.printNodesOfTree;

public class ControllerTree {
    public Scanner sc;
    public Tree tree;
    public Node[] nodesAVL;
    private SpecialSends sp = new SpecialSends();

    public ControllerTree(Scanner sc, String dataset) {
        this.sc = sc;
        this.tree = new Tree(ReadFromFileTree.readNodesFromFile(dataset));
        this.sp.desmarkSpecialSends = false;
    }

    public float getValidFloat(String option){
        String frase;
        float nivell = 0;
        boolean ok;
        do{
            System.out.print(option); // "Minimum level: "
            frase = sc.nextLine();
            try{
                nivell = Float.parseFloat(frase);
                if (nivell > 0) {
                    ok = true;
                } else {
                    System.out.println("A hero's level must be positive!");
                    ok = false;
                }
            } catch (NumberFormatException e){
                System.out.println("A hero's level must consist of numbers only. Please try again.");
                ok = false;
            }
        } while (!ok);
        return nivell;
    }

    public int getValidInt(String option_, int max){
        try {
            int option = Integer.parseInt(option_);
            if (option >= 0 && option <= max) {
                return option;
            }
        } catch (NumberFormatException e) {
            System.out.println("A hero's ID must consist of numbers only. Please try again.");
            return -1;
        }
        System.out.println("A hero's ID must be positive. Please try again.");
        return -1;
    }

    public Node getValidNode(String option){
        boolean ok = true;
        Node node;
        float nivell;
        do {
            nivell = getValidFloat(option);
            node = tree.cerca(tree.root, nivell);
            ok = true;
            if (node == null){
                ok = false;
                System.out.println("No hero exists with this power level. Please try again.");
            }
        } while (!ok);
        return node;
    }

    public void representTree(){
        String option_;
        boolean ok = true;
        int option = 0;
        do {
            System.out.println("How would you like to display the tree?");
            System.out.println("\t1. Graphically (for small datasets)\n\t2. In terminal\n\t3. Both\n");
            System.out.print("Choose an option: ");
            try {
                option = Integer.parseInt(sc.nextLine());
                if (option >= 1 && option <= 3) {
                    ok = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter numbers only. Please try again.");
            }
        } while (ok);

        switch(option){
            case 1:
                break;
            case 2:
                break;
            case 3:

                break;
        }
    }

    public void generarPatrulles(){
        float nivellMin = getValidFloat("Minimum level: ");
        float nivellMax;
        do {
            nivellMax = getValidFloat("Maximum level: ");
            if (nivellMax < nivellMin) {
                System.out.println("The maximum level must be greater than the minimum level!");
            }
        } while (nivellMax < nivellMin);

        List<Node> lista = tree.generacióPatrulles(nivellMin, nivellMax);
        System.out.println();
        System.out.println("Found " + lista.size() + " heroes for the patrol:\n");

        for (Node n : lista) {
            System.out.print("\t* ");
            n.printNode();
        }
    }

    public void lluitaCases() {
        Node node1;
        Node node2;
        node1 = getValidNode("First combatant's level: ");
        node2 = getValidNode("Second combatant's level: ");
        System.out.println();
        Node pare = tree.lluitaCases(node1, node2);
        if (pare == null){
            System.out.println("No judge was found for the battle between " + node1.name + " and " + node2.name + ".");
        } else {
            System.out.println("The battle between " + node1.name + " and " + node2.name + " should be judged by " + pare.name + ".");
        }
    }


    public void enviatsEspecials() {
        sp.specialSends(Tree.root);
        ArrayList<Node> selectedNodes = Tree.returnSelectedNodesOfTree(Tree.root);
        if (selectedNodes.size() == 0){
            System.out.println("The special envoys have returned from the mission.");
        } else {
            System.out.println("Sending " + selectedNodes.size() + " heroes on the special mission:\n");
            for (Node n : selectedNodes) {
                System.out.print("\t* ");
                n.printNode();
            }
        }
    }

    public void afegirHeroi(){
        int id;
        do {
            System.out.print("Hero ID: ");
            id = getValidInt(sc.nextLine(), Integer.MAX_VALUE);
        } while (id == -1);
        System.out.print("Hero name: ");
        String name = sc.nextLine();
        float poder;
        poder = getValidFloat("Hero power level: ");
        System.out.print("Hero house: ");
        String casa = sc.nextLine();
        String material;
        boolean ok;
        do{
            System.out.print("Armor material: ");
            material = sc.nextLine();
            ok = true;
            if (material.charAt(0) != '#' || material.length() != 7){
                System.out.println("Invalid armor material. Please try again.");
                ok = false;
            }
        } while (!ok);
        Node node = new Node(name, id, poder, casa, material);

        tree.insertNode(tree.root, node);
        System.out.println();
        System.out.println("The universe has expanded with the hero " + name + ".");
    }

    public void eliminarHeroi(){
        int ID;
        do {
            System.out.print("Hero ID: ");
            ID = getValidInt(sc.nextLine(), Integer.MAX_VALUE);
        } while(ID == -1);
        // Search first by ID
        String name = tree.eliminateNodeSearchingByPostOrdre(tree.root, ID);
        printNodesOfTree(tree.root);
        if (name == null){
            System.out.println("The hero to remove does not exist.");
        } else {
            System.out.println("The hero " + name + " has been discarded from the narrative.");
        }
    }

    public void showSearchedHero() {
        float power = 0;

        power = getValidFloat("Power level: ");
        Node node = tree.getHeroByPowerIterative(tree.root, power);
        System.out.println();
        if (node != null) {
            System.out.print("Found hero ");
            node.printNode();
        } else {
            System.out.println("The hero does not exist.");
        }
    }

    public void treeVisualualizer() {
        tree.printTreeConsole();
        if(Controller.getDataset().equals("XXS.paed") || Controller.getDataset().equals("XS.paed")){
            System.out.println("Do you also want to show the 2D visualization? (Type 'Yes')");
            Scanner sc = new Scanner(System.in);
            String resposta = sc.nextLine();
            if (resposta.equalsIgnoreCase("Yes")) {
                BinaryTreeVisualizer binaryTreeVisualizer = new BinaryTreeVisualizer(this.tree, null, false);
                binaryTreeVisualizer.start();
            }
        }
    }


    public void redistribucioMentors(String dataset){
        nodesAVL = ReadFromFileTree.readNodesFromFile(dataset);
        BinaryTreeAVL binaryTreeAVL = new BinaryTreeAVL(nodesAVL);
        System.out.println("\nThe mentors have been redistributed. The tree now has " + binaryTreeAVL.root.height + " levels.");
        if(Controller.getDataset().equals("XXS.paed") || Controller.getDataset().equals("XS.paed")){
            System.out.println("\nDo you also want to show the 2D visualization? (Type 'Yes')");
            String resposta = sc.nextLine();
            if (resposta.equalsIgnoreCase("Yes")) {
                BinaryTreeVisualizer binaryTreeVisualizer = new BinaryTreeVisualizer(null, binaryTreeAVL, true);
                binaryTreeVisualizer.start();
            }
        }
    }
}

