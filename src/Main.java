public class Main {
    public static void main(String[] args) {
        Student st1 = new Student("S001", "Mbappe", 27, 9.3);
        Student st2 = new Student("S002", "Olise", 24, 8.9);
        Student st3 = new Student("S003", "Dembele", 29, 9.1);

        st1.printInfo();
        st2.printInfo();
        st3.printInfo();

        System.out.println("Tổng số sinh viên là: " + Student.getCount());
    }
}