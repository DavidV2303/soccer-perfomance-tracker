public class Main {
    public static void main(String[] args) {

        Player player1 = new Player("Lamine Yamal", 23, 18);
        Player player2 = new Player("Kylian Mbappe", 40, 6);

        player1.printInfo();
        player2.printInfo();

        if (player1.totalContributions() > player2.totalContributions()){
            System.out.println(player1.getName() + " is more effective.");
        }else{
            System.out.println(player2.getName() + " is more effective.");
        }
    }
}
