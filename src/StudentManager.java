class Student {
    private static int counter = 0;
    private String name;
    private String rollNumber;
    private int[] marks = new int[3];


    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
        counter++;
        this.rollNumber = "CSE24" + String.format("%04d", counter);
    }


    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: ");
        for (int i = 0; i < marks.length; i++) {
            System.out.println(" Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println();
    }


    public String getRollNumber() {
        return rollNumber;
    }


    public int[] getMarks() {
        return marks;
    }
}

public class StudentManager {
    public static void main(String[] args) {

        Student[] students = new Student[3];
        students[0] = new Student("Samruddhi", new int[] {85, 90, 78});
        students[1] = new Student("Rishabh", new int[] {75, 88, 84});
        students[2] = new Student("Kishan", new int[] {92, 81, 77});


        System.out.println("All Student Details:");
        for (Student s : students) {
            s.displayDetails();
        }


        String searchRoll = "CSE240002";
        System.out.println("Searching for roll number: " + searchRoll);
        boolean found = false;
        for (Student s : students) {
            if (s.getRollNumber().equals(searchRoll)) {
                System.out.println("Student found:");
                s.displayDetails();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student with roll number " + searchRoll + " not found.");
        }


        int[] totalMarks = new int[3];
        for (Student s : students) {
            int[] m = s.getMarks();
            for (int i = 0; i < m.length; i++) {
                totalMarks[i] += m[i];
            }
        }
        System.out.println("Average Marks for each subject:");
        for (int i = 0; i < totalMarks.length; i++) {
            System.out.printf(" Subject %d: %.2f%n", i + 1, (double) totalMarks[i] / students.length);
        }
    }
}
