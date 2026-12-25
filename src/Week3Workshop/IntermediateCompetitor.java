package Week3Workshop;

public class IntermediateCompetitor extends XXXcompetitor {

    public IntermediateCompetitor(int id, Name name, String level, String country) {
        super(id, name, level, country);
    }

    @Override
    public double getOverallScore() {
        return 70.0;
    }
}