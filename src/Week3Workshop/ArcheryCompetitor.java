package Week3Workshop;

public class ArcheryCompetitor extends Competitor {

    @Override
    public String getFullDetails() {
        return "Archery Competitor";
    }

    public void shootArrow() {
        System.out.println("Archery competitor is shooting arrows.");
    }

}