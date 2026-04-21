public class Player {

    private String name;
    private int goals, assists;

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
        System.out.println(name + " | Goals: " + goals + " | Assists: " + assists);
    }

}
