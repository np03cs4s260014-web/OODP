package Week3Tutorial;

class Competitor {

    public void getOverallScore() {
        System.out.println("Competitor Score");
    }

}

class Shooter extends Competitor {

    @Override
    public void getOverallScore() {
        System.out.println("Shooter Score");
    }

    public void displayGunType() {
        System.out.println("Gun: AK-47");
    }

}

public class Task5 {

    public static void main(String[] args) {

        Competitor c1 = new Shooter();

        c1.getOverallScore();

        if (c1 instanceof Shooter) {

            Shooter s1 = (Shooter) c1;

            s1.displayGunType();

        }

    }

}
