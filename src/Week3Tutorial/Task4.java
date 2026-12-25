package Week3Tutorial;

class Competitors {

    public void getName() {
        System.out.println("Name: Unknown");
    }

    public void getOverallScore() {
        System.out.println("Competitor Score");
    }

}

class Runners extends Competitors {
    @Override
    public void getName() {
        System.out.println("Name: Ram");
    }

    @Override
    public void getOverallScore() {
        System.out.println("Runner Score: 95");
    }

    public void displayRunningSpeed() {
        System.out.println("Running Speed: 20 km/hr");
    }

}

class CompetitionManager {

    public void showDetails(Competitors c) {

        c.getName();

        c.getOverallScore();

    }

}

public class Task4 {

    public static void main(String[] args) {

        Runners r1 = new Runners();

        Competitors c1 = r1;

        CompetitionManager manager = new CompetitionManager();

        manager.showDetails(c1);

    }

}
