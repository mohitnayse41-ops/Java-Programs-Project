import java.util.ArrayList;

// Keeps all students and subjects in ArrayLists and handles all result features
public class ResultManager {
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Subject> subjects = new ArrayList<>();
    private ResultCalculator calculator = new ResultCalculator();

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }

    public void addSubject(String name) {
        subjects.add(new Subject(name));
    }

    // Calculate result of the new student, save it and refresh ranks
    public void addStudent(Student s) {
        calculator.calculate(s);
        students.add(s);
        updateRanks();
    }

    // Rank = 1 + number of students having higher total (same total = same rank)
    public void updateRanks() {
        for (Student a : students) {
            int rank = 1;
            for (Student b : students) {
                if (b.getTotal() > a.getTotal()) {
                    rank++;
                }
            }
            a.setRank(rank);
        }
    }

    public Student findByRoll(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                return s;
            }
        }
        return null;
    }

    // Search by name (ignores upper/lower case, partial name allowed)
    public ArrayList<Student> findByName(String name) {
        ArrayList<Student> found = new ArrayList<>();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(name.trim().toLowerCase())) {
                found.add(s);
            }
        }
        return found;
    }

    // Show full details of one student
    public void showDetails(Student s) {
        System.out.println("\nRoll No    : " + s.getRollNo());
        System.out.println("Name       : " + s.getName());
        for (Marks m : s.getMarksList()) {
            System.out.println(m.getSubject().getName() + " : " + m.getScore());
        }
        System.out.println("Total      : " + s.getTotal());
        System.out.printf("Percentage : %.2f%%\n", s.getPercentage());
        System.out.println("Grade      : " + s.getGrade());
        System.out.println("Result     : " + s.getResult());
        System.out.println("Rank       : " + s.getRank());
    }

    // Show one line per student
    public void showAll() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        System.out.printf("%-6s %-15s %-6s %-8s %-6s %-7s %-4s\n",
                "Roll", "Name", "Total", "Percent", "Grade", "Result", "Rank");
        for (Student s : students) {
            System.out.printf("%-6d %-15s %-6d %-8.2f %-6s %-7s %-4d\n", s.getRollNo(), s.getName(),
                    s.getTotal(), s.getPercentage(), s.getGrade(), s.getResult(), s.getRank());
        }
    }

    // Topper = student(s) with the highest total (rank 1)
    public void showTopper() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        System.out.println("CLASS TOPPER");
        for (Student s : students) {
            if (s.getRank() == 1) {
                System.out.printf("%s (Roll %d) - Total: %d, Percentage: %.2f%%\n",
                        s.getName(), s.getRollNo(), s.getTotal(), s.getPercentage());
            }
        }
    }

    // Average of each subject = sum of marks / number of students
    public void showSubjectAverage() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        for (int i = 0; i < subjects.size(); i++) {
            int sum = 0;
            for (Student s : students) {
                sum += s.getMarksList().get(i).getScore();
            }
            System.out.printf("%-15s : %.2f\n", subjects.get(i).getName(), (double) sum / students.size());
        }
    }

    // Students whose overall result is Fail (failed in any subject)
    public void showFailed() {
        boolean any = false;
        for (Student s : students) {
            if (s.getResult().equals("Fail")) {
                any = true;
                System.out.print(s.getRollNo() + " - " + s.getName() + " (failed in:");
                for (Marks m : s.getMarksList()) {
                    if (m.getScore() < 40) {
                        System.out.print(" " + m.getSubject().getName() + "(" + m.getScore() + ")");
                    }
                }
                System.out.println(" )");
            }
        }
        if (!any) {
            System.out.println("No failed students.");
        }
    }

    // Show students sorted by rank (highest total first)
    public void showRanking() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        ArrayList<Student> sorted = new ArrayList<>(students);
        for (int i = 0; i < sorted.size() - 1; i++) {
            for (int j = 0; j < sorted.size() - 1 - i; j++) {
                if (sorted.get(j).getTotal() < sorted.get(j + 1).getTotal()) {
                    Student temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                }
            }
        }
        System.out.printf("%-5s %-6s %-15s %-6s\n", "Rank", "Roll", "Name", "Total");
        for (Student s : sorted) {
            System.out.printf("%-5d %-6d %-15s %-6d\n", s.getRank(), s.getRollNo(), s.getName(), s.getTotal());
        }
    }

    // Recalculate the result of one student (menu option 5)
    public void calculateResult(Student s) {
        calculator.calculate(s);
        updateRanks();
        showDetails(s);
    }
}
