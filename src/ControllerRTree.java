import RTree.*;
import RTree.ReadFromFileRTree;
import RTree.RTree;

import java.time.LocalDate;
import java.util.*;

public class ControllerRTree {
    public Scanner sc;
    public RTree rTree;
    public NodeR[] nodes;

    public ControllerRTree(Scanner sc, String dataset) {
        this.sc = sc;
        nodes = ReadFromFileRTree.readNodesFromFile(dataset);
        rTree = new RTree(nodes);
        System.out.println();
    }

    public int getValidInt(String option_, int max, boolean message){
        try {
            int option = Integer.parseInt(option_);
            if (option >= 0 && option <= max) {
                return option;
            }
        } catch (NumberFormatException e) {
            System.out.print(message ? "The number of battles" : "A player's ID");
            System.out.println(" must consist of numbers only. Please try again.");
            return -1;
        }
        System.out.print(message ? "The number of battles" : "A player's ID");
        System.out.println(" must be positive. Please try again.");
        return -1;
    }

    public void insertJugador(){
        int id, batallesRe, batallesGu;
        String nom, pvp, color;
        boolean PvP = false;
        int okPvP;
        do{
            System.out.print("ID: ");
            id = getValidInt(sc.nextLine(), Integer.MAX_VALUE, false);
            if (rTree.cercaID(id, rTree.root, false)){
                id = -1;
                System.out.println("This ID is already used by another player. Please try again.");
            }
        } while (id == -1);

        System.out.print("Name: ");
        nom = sc.nextLine();

        do{
            System.out.print("Battles fought: ");
            batallesRe = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
        } while (batallesRe == -1);

        do{
            System.out.print("Battles won: ");
            batallesGu = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
        } while (batallesGu == -1);
        do{
            okPvP = -1;
            System.out.print("PvP enabled (yes/no): ");
            pvp = sc.nextLine();
            if (pvp.equalsIgnoreCase("yes")){
                PvP = true;
                okPvP = 1;
            } else if (pvp.equalsIgnoreCase("no")){
                PvP = false;
                okPvP = 1;
            }
        } while (okPvP == -1);
        do{
            System.out.print("Profile color: ");
            color = sc.nextLine();
            okPvP = 1;
            if (color.charAt(0) != '#' || color.length() != 7){
                System.out.println("Invalid color. Please try again.");
                okPvP = 0;
            }
        } while (okPvP == 0);

        NodeR nodeR = new NodeR(id, nom, LocalDate.now().toString(),batallesRe,batallesGu,PvP,color);
        rTree.insertNode(nodeR);
        System.out.println("Player " + nom + " has entered the system!");
    }

    public void eliminarJugador(){
        int id;
        String nom = "";
        do {
            System.out.print("Enter the ID of the player to remove: ");
            id = getValidInt(sc.nextLine(), Integer.MAX_VALUE, false);
        } while (id == -1);
        System.out.println();
        nom = EliminarRTree.eliminatePlayer(rTree, id);
        if (nom == null) {
            System.out.println("No player exists with this ID!");
        } else {
            System.out.println("Player " + nom + " has been removed from the system!");
        }
    }

    public void representacioGrafica(){
        RTreeVisualizer rTreeVisualizer = new RTreeVisualizer(rTree);
        rTreeVisualizer.start();
    }

    public void cercaDivisions(){
        int minimRe = -1;
        int maximRe = -1;
        int minimGu = -1;
        int maximGu = -1;
        do {
            System.out.print("Enter the minimum number of battles fought: ");
            minimRe = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
        } while (minimRe == -1);
        do{
            System.out.print("Enter the minimum number of battles won: ");
            minimGu = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
        } while (minimGu == -1);
        do {
            System.out.print("Enter the maximum number of battles fought: ");
            maximRe = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
        } while (maximRe == -1);
        do{
            System.out.print("Enter the maximum number of battles won: ");
            maximGu = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
        } while (maximGu == -1);

        List<NodeR> nodes;
        nodes = rTree.cercaDivisions(minimRe, maximRe, minimGu, maximGu);
        System.out.println();
        System.out.println("Found " + nodes.size() + " players in this range!");
        for (NodeR n : nodes) {
            n.printingNode();
        }
    }

    public void formacioGrups(){
        int batallesRealitzades = -1;
        int batallesGuanyades = -1;
        int jugadors = -1;
        do {
            System.out.print("Enter the number of battles fought: ");
            batallesRealitzades = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
        } while (batallesRealitzades == -1);
        do{
            System.out.print("Enter the number of battles won: ");
            batallesGuanyades = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
        } while (batallesGuanyades == -1);
        do {
            System.out.print("Enter the number of players to search for: ");
            jugadors = getValidInt(sc.nextLine(), Integer.MAX_VALUE, true);
            if (jugadors == 0){
                System.out.println("The number of players to search for must be positive.");
                jugadors = -1;
            }
        } while (jugadors == -1);

        NodeR point = new NodeR(999999, "KnnPoint", "2025-01-01", batallesRealitzades, batallesGuanyades, true, "#FFFFFF");
        Queue<NodeR> knn;
        knn = rTree.knn(point, jugadors);

        //nodes = la funcion

        List<NodeR> nodes = new ArrayList<>(knn);
        nodes.sort(Comparator.comparingDouble(n -> n.calculateDistance(point)));

        System.out.println("The " + nodes.size() + " closest players are:");

        if (jugadors > 5 && jugadors % 2 == 0) {
            List<NodeR> team1 = new ArrayList<>();
            List<NodeR> team2 = new ArrayList<>();

            int totalFoughtBattlesTeam1 = 0;
            int totalWonBattlesTeam1 = 0;
            int totalFoughtBattlesTeam2 = 0;
            int totalWonBattlesTeam2 = 0;

            for (NodeR player : knn) {

                double totalBattlesTeam1;
                double totalBattlesTeam2;

                if (totalFoughtBattlesTeam1 == 0) {
                    totalBattlesTeam1 = 0;
                } else {
                    totalBattlesTeam1 = (double) totalWonBattlesTeam1 / totalFoughtBattlesTeam1;
                }

                if (totalFoughtBattlesTeam2 == 0) {
                    totalBattlesTeam2 = 0;
                } else {
                    totalBattlesTeam2 = (double) totalWonBattlesTeam2 / totalFoughtBattlesTeam2;
                }

                if ((team1.size() < jugadors / 2 && totalBattlesTeam1 <= totalBattlesTeam2) || team2.size() >= jugadors / 2) {
                    team1.add(player);
                    totalFoughtBattlesTeam1 += player.battlesPlayed;
                    totalWonBattlesTeam1 += player.battlesWinned;
                } else {
                    team2.add(player);
                    totalFoughtBattlesTeam2 += player.battlesPlayed;
                    totalWonBattlesTeam2 += player.battlesWinned;
                }
            }

            String team1Colour = getAvgColour(team1);
            String team2Colour = getAvgColour(team2);
            System.out.println("Team 1 - Average color: " + team1Colour + ":");
            for (NodeR player : team1) {
                player.printingNode();
            }

            System.out.println("Team 2 - Average color: " + team2Colour + ":");
            for (NodeR player : team2) {
               player.printingNode();
            }
        } else {
            for (NodeR n : nodes) {
                n.printingNode();
            }
        }

    }


    // Traverse and return a list of all players with PvP enabled
    private List<NodeR> getAllPlayers(Rectangle current) {
        List<NodeR> players = new ArrayList<>();
        collectPlayersRecursive(current, players);

        return players;
    }

    private void collectPlayersRecursive(Rectangle rectangle, List<NodeR> players) {
        if (rectangle == null) {
            return;
        }
        // If the node is a leaf, it contains players
        if (rectangle.isLeaf()) {
            for (Figure child : rectangle.getChilds()) {
                NodeR point = (NodeR) child;
                if (point.isPvp()) {
                    players.add(point);
                }
            }
        }
        // Otherwise, traverse child subtrees
        else {
            for (Figure child : rectangle.getChilds()) {
                Rectangle childRectangle = (Rectangle) child;
                collectPlayersRecursive(childRectangle, players);
            }
        }
    }

    private void calculateDistanceForFormation(List<NodeR> players, int foughtBattles, int wonBattles) {
        for (NodeR player : players) {
            double distance = 0;
            if (player.isPvp()) {
                // Euclidean distance (straight-line distance between 2 points)
                // Symmetric
                distance = Math.sqrt(Math.pow(player.getY() - foughtBattles, 2) + Math.pow(player.getX() - wonBattles, 2));
                player.setNodeDistance(distance);
            }
            else {
                player.setNodeDistance(Double.MAX_VALUE); // If not PvP, assign max value to push to the end
            }
        }
    }

    private String getAvgColour(List<NodeR> team) {
        int totalRed = 0;
        int totalGreen = 0;
        int totalBlue = 0;

        for (NodeR player : team) {
            String colour = player.getRGB_profile();

            if (colour.startsWith("#")) {
                colour = colour.substring(1); // remove the '#' character
            }

            int red = Integer.parseInt(colour.substring(0, 2), 16);
            int green = Integer.parseInt(colour.substring(2, 4), 16);
            int blue = Integer.parseInt(colour.substring(4, 6), 16);
            totalRed += red;
            totalGreen += green;
            totalBlue += blue;
        }

        int totalTeam = team.size();
        int averageRed = totalRed / totalTeam;
        int averageGreen = totalGreen / totalTeam;
        int averageBlue = totalBlue / totalTeam;

        return String.format("#%02X%02X%02X", averageRed, averageGreen, averageBlue);
    }

}
