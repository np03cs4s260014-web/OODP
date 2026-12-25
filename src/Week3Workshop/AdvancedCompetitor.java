package Week3Workshop;

public class AdvancedCompetitor extends XXXcompetitor {

    public AdvancedCompetitor(int id, Name name, String level, String country) {
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore() {
        return 90.0;
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is receiving extra training.");
    }
}