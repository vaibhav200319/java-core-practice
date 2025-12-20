package OOPsPractice;

public class Student {

    private String name;
    private int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    void checkResult() {
        if (marks >= 40) {
            System.out.println(name + " : Pass");
        } else {
            System.out.println(name + " : Fail");
        }
    }
}

