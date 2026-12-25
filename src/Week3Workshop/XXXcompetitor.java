package Week3Workshop;

public class XXXcompetitor {

    private int competitorID;
    private Name name;
    private String level;
    private String country;

    public XXXcompetitor(int competitorID, Name name,
                         String level, String country) {

        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    public void setCompetitorID(int competitorID) {
        this.competitorID = competitorID;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        return 0.0;
    }
}
