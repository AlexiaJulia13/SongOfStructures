import Tables.*;

import java.util.ArrayList;
import java.util.Scanner;

public class ControllerTables {
    private Scanner sc;
    private Production[] productions;
    private Table table;

    public ControllerTables(Scanner sc, String dataset) {
        this.sc = sc;
        this.productions = ReadFromFileTables.readProductionsFromFile(dataset);
        table = new Table(productions);
    }

    public int getValidInt(String option_, int max){
        try {
            int option = Integer.parseInt(option_);
            if (option >= 0 && option <= max) {
                return option;
            }
        } catch (NumberFormatException e) {
            System.out.println("\tRevenue must consist of numbers only. Please try again.");
            return -1;
        }
        System.out.println("\tRevenue must be positive. Please try again.");
        return -1;
    }

    public void inserirProduccio(){
        int revenue;
        System.out.print("Production name: ");
        String nom = sc.nextLine();
        Type tipus = null;
        boolean valido = false;

        while (!valido) {
            System.out.print("Production type: ");
            String entrada = sc.nextLine().toUpperCase();

            try {
                tipus = Type.valueOf(entrada);
                valido = true;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid type. Please try again.");
            }
        }
        do {
            System.out.print("Revenue generated: ");
            String diners = sc.nextLine();
            revenue = getValidInt(diners, Integer.MAX_VALUE);
        } while (revenue == -1);

        // Call insert function
        Production prod = new Production(nom, tipus.toString(), revenue);
        table.insertProduction(prod, false);
        String[] tipuss = {"movie", "book", "game", "video game", "series", "theater"};
        System.out.println();
        System.out.println("The " + tipuss[tipus.ordinal()] + " " + nom + " has been registered!");
    }

    public void eliminarProduccio(){
        String nom;
        System.out.print("Enter the name of the production to remove: ");
        nom = sc.nextLine();
        Production prod;
        try {
            prod = table.eliminateProductionByKey(nom);
        } catch (RuntimeException e) {
            nom = null;
            prod = null;
        }
        System.out.println();
        if (prod == null) {
            System.out.println("No production exists with this name.");
        } else {
            System.out.print("The production ");
            prod.printProd();
            System.out.println(" has been removed from the system!");
        }
    }

    public void consulta(){
        System.out.print("Enter the name of the production to query: ");
        String nom = sc.nextLine();

        Production production = table.getProductionByKey(nom);
        System.out.println();
        if (production == null){
            System.out.println("No production exists with this name! Please try again.");
        } else {
            System.out.print("Found the following production: ");
            production.printProd();
            System.out.println();
        }
    }

    public void cercaFacturacio() {
        int minim;
        int maxim;
        do {
            System.out.print("Enter the minimum revenue: ");
            String optin = sc.nextLine();
            minim = getValidInt(optin, Integer.MAX_VALUE);
        } while (minim == -1);
        do {
            System.out.print("Enter the maximum revenue: ");
            String optin = sc.nextLine();
            maxim = getValidInt(optin, Integer.MAX_VALUE);
            if(maxim < minim){
                System.out.println("The maximum value must be greater than the minimum.");
            }
        } while (maxim == -1 || maxim < minim);

        ArrayList<Production> productions = table.findProductionByRevenue(minim, maxim);
        System.out.println();
        if (productions.isEmpty()){
            System.out.println("No productions found in this range!");
        } else {
            System.out.println("Productions in this range:");
            for (Production production : productions) {
                System.out.print("\t* ");
                production.printProd();
                System.out.println();
            }
        }

    }

    public void estadistiques(){
        int[] statistics = table.findStatistics();
        TableVisualizer tableVisualizer = new TableVisualizer(statistics);
        tableVisualizer.setVisible(true);
        System.out.println("Statistics:");
        System.out.println("\t* Books: "+ statistics[1]);
        System.out.println("\t* Movies: "+ statistics[0]);
        System.out.println("\t* Video games: "+ statistics[3]);
        System.out.println("\t* Games: "+ statistics[2]);
        System.out.println("\t* Series: "+ statistics[4]);
        System.out.println("\t* Theater: "+ statistics[5]);
    }
}
