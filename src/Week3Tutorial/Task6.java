package Week3Tutorial;

class Competitorr {

    public void getOverallScore() {
        System.out.println("Competitor Score");
    }
}

class Shootr extends Competitorr {

    @Override
    public void getOverallScore() {
        System.out.println("Shooter Score");
    }

    public void displayGunType() {
        System.out.println("Gun: AK-47");
    }
}

class Runnerr extends Competitorr {

    @Override
    public void getOverallScore() {
        System.out.println("Runner Score");
    }

    public void displayRunningSpeed() {
        System.out.println("Running Speed: 20 km/hr");
    }
}

public class Task6 {

    public static void main(String[] args) {

        Competitor c1 = new Competitor();

        try {

            Runner r1 = (Runner) c1;

            r1.getOverallScore();

        } catch (ClassCastException e) {

            System.out.println("Cannot downcast Competitor to Runner!");

        }
    }
}
