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


}
