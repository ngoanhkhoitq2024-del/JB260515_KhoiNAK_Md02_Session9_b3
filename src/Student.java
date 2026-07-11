public class Student {
    private String id;
    private String fullName;
    private int age;
    private double gpa;
    private static int count = 0;
    private static final double MIN_GPA = 0.0;
    private static final double MAX_GPA = 4.0;

    public Student(String id, String fullName, int age, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        count++;

        if (gpa >= MIN_GPA  && gpa <= MAX_GPA) {
            this.gpa = gpa;
        } else {
            System.out.println("GPA không hợp lệ");
            this.gpa = MIN_GPA;
        }
    }

    public void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println();
    }

    public static int getCount() {
        return count;
    }
}
