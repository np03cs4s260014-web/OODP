package Week3Workshop;

public class Main {

    public static void main(String[] args) {

        Name n = new Name("Ram", "Sharma+");

        XXXcompetitor c = new XXXcompetitor(
            101, n, "Beginner", "Nepal"
        );

        System.out.println(c.getCompetitorID());
        System.out.println(c.getName().getFirstName());
        System.out.println(c.getLevel());
        System.out.println(c.getCountry());
        
        c.setCountry("United Kingdom");
        c.setLevel("Advanced");

        System.out.println("After updating:");

        System.out.println(c.getLevel());
        System.out.println(c.getCountry());

        System.out.println(c.getOverallScore());
    }
}