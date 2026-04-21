import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Player player1 = new Player("Lamine Yamal", 23, 18);
        Player player2 = new Player("Vinicius Junior", 17, 14);
        Player player3 = new Player("Erling Haaland",34, 7 );
        Player player4 = new Player("Kylian Mbappe", 42,6);
        Player player5 = new Player("Michael Olise", 18,29);

        Player.addPlayer(player1);
        Player.addPlayer(player2);
        Player.addPlayer(player3);
        Player.addPlayer(player4);
        Player.addPlayer(player5);

        ArrayList<Player> players = Player.getPlayers();

        Player bestPlayer = players.get(0);

        for (Player player : players){
            player.printInfo();
            System.out.println(" | Total Contributions: " + player.totalContributions());

            if(player.totalContributions() > bestPlayer.totalContributions()){
                bestPlayer = player;
            }
        }

        System.out.println("Best Player: " + bestPlayer.getName());




    }
}
