import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Team team = new Team();

        team.loadFromFile();

        while(true){

            System.out.println("\nMenu:");
            System.out.println("1. Add Player");
            System.out.println("2. View All Players");
            System.out.println("3. Show Best Player");
            System.out.println("4. Search Player");
            System.out.println("5. Update Player");
            System.out.println("6. Delete Player");
            System.out.println("7. Filter Players by Contributions");
            System.out.println("8. Exit");



            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1){

                System.out.println("Enter the player's name: ");
                String name = scanner.nextLine();

                while(name.trim().isEmpty()){
                    System.out.println("Invalid name. Try again:");
                    name = scanner.nextLine();
                }

                System.out.println("Enter goals: ");
                int goals = scanner.nextInt();
                scanner.nextLine();

                while(goals < 0 ) {
                    System.out.println("Invalid input. Goals cannot be negative. Try again:");
                    goals = scanner.nextInt();
                    scanner.nextLine();
                }

                System.out.println("Enter Assists: ");
                int assists = scanner.nextInt();
                scanner.nextLine();

                while(assists < 0){
                    System.out.println("Invalid input. Assists cannot be negative. Try again:");
                    assists = scanner.nextInt();
                    scanner.nextLine();
                }

                Player player = new Player(name,goals,assists);
                team.addPlayer(player);

            } else if (choice == 2) {

                team.printAllPlayers();
                System.out.println();

            } else if (choice == 3) {

                if (team.getPlayers().isEmpty()){

                    System.out.println("No Players available.");

                }else {

                    System.out.println("Best Player: " + team.getBestPlayer().getName());

                }

            } else if (choice == 4) {

                System.out.println("Enter the player's name: ");
                String name = scanner.nextLine();

                Player found = team.searchPlayer(name);

                if(found == null){
                    System.out.println("Player not found");
                }
                else{
                    System.out.println("Player Found:");
                    found.printInfo();

                }

            } else if (choice == 5) {

                System.out.println("Enter the player's name: ");
                String name = scanner.nextLine();

                Player found = team.searchPlayer(name);
                if (found == null) {
                    System.out.println("Player not Found. Update Failed");
                }else {
                    System.out.println("Update Player's goals: ");
                    int goals = scanner.nextInt();

                    System.out.println("Update Player's assists: ");
                    int assists = scanner.nextInt();

                    System.out.println("Player updated successfully");


                    team.updatePlayer(name, goals, assists);
                }

            } else if (choice == 6) {

                System.out.println("Enter the player's name: ");
                String name = scanner.nextLine();
                Player found = team.searchPlayer(name);
                if (found == null) {
                    System.out.println("Player not found. Nothing Removed.");
                }else{
                    team.removePlayerByName(name);
                    System.out.println("Player removed successfully");
                }

            }else if(choice == 7){

                System.out.println("Enter minimum contributions: ");
                int contributions = scanner.nextInt();
                List<Player> filtered = team.filterByContributions(contributions);

                if(filtered.isEmpty()){
                    System.out.println("No players found with that many contributions.");
                } else{
                    for (Player player : filtered){
                        player.printInfo();
                        System.out.println(" | Total Contributions: " + player.totalContributions());
                    }
                }

            } else if (choice == 8) {

                team.saveToFile();
                scanner.close();
                break;

            }


        }


    }
}
