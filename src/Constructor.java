import java.util.ArrayList;


public class Constructor {
    public static void main(String args[]) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(81);
        marks.add(92);
        marks.add(55);
        marks.add(86);
        marks.add(96);

        int high = marks.get(0);
        int low = marks.get(0);

        for (int mark : marks) {
            if (mark > high) {
                high = mark;
            }
            if (mark < low) {
                low = mark;
            }
        }

            System.out.println("Marks of students: " + marks);
            System.out.println("Highest marks: " + high);
            System.out.println("Lowest marks: " + low);
    }
}

