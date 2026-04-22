import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while(true){

            ArrayList<Player> players = Player.getPlayers();

            System.out.println("Press one of the numbers for the following options: ");
            System.out.println("\nMenu:");
            System.out.println("1. Add Player");
            System.out.println("2. View All Players");
            System.out.println("3.Show Best Player");
            System.out.println("4.Exit");


            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1){
                String tempName;
                System.out.println("Enter the player's name: ");
                tempName = scanner.nextLine();

                int tempGoals;
                System.out.println("Enter goals: ");
                tempGoals = scanner.nextInt();
                scanner.nextLine();

                int tempAssists;
                System.out.println("Enter Assists: ");
                tempAssists = scanner.nextInt();
                scanner.nextLine();

                Player player = new Player(tempName,tempGoals,tempAssists);
                Player.addPlayer(player);

            } else if (choice == 2) {
                for (Player player : players) {
                    System.out.println();
                    player.printInfo();
                    System.out.println(" | Total Contributions: " + player.totalContributions() + "\n");

                }
            } else if (choice ==3) {
                if(players.isEmpty()){
                    System.out.println("No Players avaialbel. \n");
                }else {
                    Player bestPlayer = players.get(0);
                    for (Player player : players) {

                        if (player.totalContributions() > bestPlayer.totalContributions()) {
                            bestPlayer = player;
                        }
                    }
                    System.out.println("\nBest Player: " + bestPlayer.getName() + "\n");
                }

            } else if (choice == 4) {
                scanner.close();
                break;
            }


        }


    }
}
