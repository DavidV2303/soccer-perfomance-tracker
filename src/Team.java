import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Team {

    private List<Player> players = new ArrayList<>();

    public void addPlayer(Player player){
        players.add(player);
    }

    public List<Player> getPlayers(){
        return players;
    }

    public Player getBestPlayer () {


        if(players.isEmpty()){
            return null;
        }

        Player bestPlayer = players.get(0);

        for (Player player : players) {

            if (player.totalContributions() > bestPlayer.totalContributions()) {
                bestPlayer = player;
            }

        }
        return bestPlayer;
    }

    public void printAllPlayers(){
        for(Player player : players){
            player.printInfo();
            System.out.println();
        }
    }

    public Player searchPlayer(String name){
        for (Player player : players){
            if (player.getName().equals(name)) {
                return player;
            }
        }
        return null;
    }

    public void removePlayerByName(String name){
        for (int i = 0; i < players.size(); i++){
            if(players.get(i).getName().equals(name)){
                players.remove(i);
                break;
            }
        }
    }

    public void updatePlayer(String name, int updatedGoals, int updatedAssists){
        for (Player player : players){
            if (player.getName().equals(name)){
                player.setGoals(updatedGoals);
                player.setAssists(updatedAssists);
                break;

            }
        }
    }

    public List<Player> filterByContributions(int min){
        List<Player> playersByContributions = new ArrayList<>();

        for(Player player : players){
            if(player.totalContributions() >= min){
                playersByContributions.add(player);
            }
        }

        return playersByContributions;

    }

    public void saveToFile(){
        try{
            FileWriter writer = new FileWriter("players.txt");

            for (Player player : players){
                writer.write(player.getName() + "," + player.getGoals() + ","+ player.getAssists() + "\n");
            }

            writer.close();

        }catch(IOException e){
            System.out.println("Error saving file.");
        }
    }

    public void loadFromFile(){
        players.clear();

        try {
            File file = new File("Players.txt");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                String[] parts = line.split(",");

                String name = parts[0];
                int goals = Integer.parseInt(parts[1]);
                int assists = Integer.parseInt(parts[2]);

                Player player = new Player(name, goals, assists);
                players.add(player);
            }

            fileScanner.close();

        }catch (Exception e){
            System.out.println("No saved file found or error loading data.");

        }
    }


}
