package Week3Workshop;

public class EsportsCompetitor extends Competitor {

    @Override
    public String getFullDetails() {
        return "Esports Competitor";
    }

    public void playGame() {
        System.out.println("Esports competitor is playing a game.");
    }

    public void getGamePlayed() {
        System.out.println("Game played: Valorant");
    }
}