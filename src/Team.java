import java.util.ArrayList;

public class Team {

    private ArrayList<Player> players = new ArrayList<>();

    public void addPlayer(Player player){
        players.add(player);
    }

    public ArrayList<Player> getPlayers(){
        return players;
    }

    public Player getBestPlayer () {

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

}
