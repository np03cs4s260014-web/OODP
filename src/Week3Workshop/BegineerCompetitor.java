package Week3Workshop;

public class BegineerCompetitor extends XXXcompetitor {

    public BegineerCompetitor(int id, Name name, String level, String country) {
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore() {
        return 50.0;
    }
}