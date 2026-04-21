import java.util.ArrayList;

public class Player {

    private String name;
    private int goals, assists;

    public static ArrayList <Player> players = new ArrayList<>();

    public Player(String name, int goals, int assists){
        this.name = name;
        this.goals = goals;
        this.assists = assists;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setGoals(int goals){
        this.goals = goals;
    }

    public int getGoals(){
        return goals;
    }

    public void setAssists(int assists){
        this.assists = assists;
    }

    public int getAssists(){
        return assists;
    }

    public int totalContributions(){
        return goals + assists;
    }

    public void printInfo(){
        System.out.print(name + " | Goals: " + goals + " | Assists: " + assists);
    }

    public static void addPlayer (Player player){players.add(player);}

    public static void removePlayer(Player player){
        players.remove(player);
    }

    public static ArrayList <Player> getPlayers(){
        return players;
    }


}