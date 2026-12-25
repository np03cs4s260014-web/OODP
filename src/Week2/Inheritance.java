package Week2;

class person {
    String name;
    int age;

    void displayInfo() {
        System.out.println("Name is: " + name);
        System.out.println("Age is: " + age);
    }
}

class Student extends person {
    int rollno;
}

class teacher extends person {
    String subject;
}

public class Inheritance {
    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Amisha";
        s1.age = 23;
        s1.rollno = 101;

        s1.displayInfo();
        System.out.println("Roll no:" + s1.rollno);
    }
}