public class UI {

    public void printMenu() {
        System.out.println("1. Lore Design (Graphs)");
        System.out.println("2. Hero Control (Trees)");
        System.out.println("3. Virtual Expansion (R-Trees)");
        System.out.println("4. Multimedia Domination (Tables)");
        System.out.println("\n5. Exit");
        System.out.print("\nChoose a module: ");
    }

    public void option1Menu() {
        System.out.println("\n\tA. Regional settlements");
        System.out.println("\tB. Simplified map");
        System.out.println("\tC. Travel simulation");
        System.out.println("\n\tD. Go back");
        whichTool();
    }

    private void whichTool() {
        System.out.println();
        System.out.print("Which tool would you like to use? ");
    }

    public void option2Menu() {
        System.out.println("\n\tA. Add hero");
        System.out.println("\tB. Remove hero");
        System.out.println("\tC. Visual representation");
        System.out.println("\tD. Search hero");
        System.out.println("\tE. Patrol generation");
        System.out.println("\tF. Special envoys");
        System.out.println("\tG. House battle");
        System.out.println("\tH. Mentor redistribution");
        System.out.println("\n\tI. Go back");
        whichTool();
    }

    public void option3Menu() {
        System.out.println("\n\tA. Add player");
        System.out.println("\tB. Remove player");
        System.out.println("\tC. Graphical representation");
        System.out.println("\tD. Division search");
        System.out.println("\tE. Group formation");
        System.out.println("\n\tF. Go back");
        whichTool();
    }

    public void option4Menu() {
        System.out.println("\n\tA. Add production");
        System.out.println("\tB. Remove production");
        System.out.println("\tC. Query");
        System.out.println("\tD. Search by revenue");
        System.out.println("\tE. Statistics");
        System.out.println("\n\tF. Go back");
        whichTool();
    }

    public void chooseDataset() {
        System.out.println("\n\t1. XXS");
        System.out.println("\t2. XS");
        System.out.println("\t3. S");
        System.out.println("\t4. M");
        System.out.println("\t5. L");
        System.out.println("\n\t6. Go back");
        System.out.println();
        System.out.print("Which dataset would you like to use? ");
    }


    public void printInvalidOption(){
        System.out.println("Invalid option. Please try again.");
    }

    public void welcome(){
        System.out.println("·:. Song of Structures .:·\n");
    }
}
