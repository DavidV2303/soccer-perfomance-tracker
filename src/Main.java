import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Team team = new Team();

        while(true){

            System.out.println("\nMenu:");
            System.out.println("1. Add Player");
            System.out.println("2. View All Players");
            System.out.println("3. Show Best Player");
            System.out.println("4. Search Player");
            System.out.println("5. Update Player");
            System.out.println("6. Delete Player");
            System.out.println("7. Exit");



            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1){

                System.out.println("Enter the player's name: ");
                String name = scanner.nextLine();

                System.out.println("Enter goals: ");
                int goals = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Enter Assists: ");
                int assists = scanner.nextInt();
                scanner.nextLine();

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
                    System.out.println("not found");
                }
                else{
                    found.printInfo();

                }

            } else if (choice == 5) {

                System.out.println("Enter the player's name: ");
                String name = scanner.nextLine();

                System.out.println("Update Player's goals: ");
                int goals = scanner.nextInt();

                System.out.println("Update Player's assists: ");
                int assists = scanner.nextInt();

                team.updatePlayer(name,goals,assists);

            } else if (choice == 6) {

                System.out.println("Enter the player's name: ");
                String name = scanner.nextLine();
                team.removePlayerByName(name);

            } else if (choice == 7) {

                scanner.close();
                break;

            }


        }


    }
}
