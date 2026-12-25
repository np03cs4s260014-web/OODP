package Week3Workshop;

public class ShootingCompetitor extends Competitor {

    @Override
    public String getFullDetails() {
        return "Shooting Competitor";
    }

    public void practiseShooting() {
        System.out.println("Shooting competitor is practising shooting.");
    }

}