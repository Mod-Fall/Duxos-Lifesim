import java.util.*;


public class stuffs {
    public class PlayerData {
        String name;
        int lives;
    }

    public stuffs(String[] args) {
        System.out.println("Initiating...");
        // Define shit here!

        Scanner scan = new Scanner(System.in);


        // Stop Defining shit here!
        System.out.println("Welcome to Duxo's LifeSim! \n Set your players (Formatted like: Player1, Player 2, Pla yer 3.0");


        String PlayerList = scan.nextLine();
        String[] Players = PlayerList.split(",\\s");


        System.out.println("There are " + Players.length + " Players");

        for (String player : Players) {
            System.out.println(player);
        }

        System.out.println("Now, choose a series!");
        System.out.println("TL = Third Life, LaL = Last Life, DL = Double Life, LiL = Limited Life");
        String Series = scan.nextLine();

        if(Objects.equals(Series, "TL")){
            System.out.println("You have chosen ThirdLife!");






        } else if (Objects.equals(Series, "LaL")) {
            System.out.println("You have chosen LastLife!");
        } else if (Objects.equals(Series, "DL")) {
            System.out.println("You have chosen DoubleLife!");
        }

    }
}

