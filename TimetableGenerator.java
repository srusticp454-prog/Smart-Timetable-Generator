class Subject {
    String name;
    String teacher;
    String room;

    Subject(String name, String teacher, String room) {
        this.name = name;
        this.teacher = teacher;
        this.room = room;
    }
}

public class TimetableGenerator {

    Subject[] subjects;
    String[] slots;
    int[] assignment;

    public TimetableGenerator(Subject[] subjects, String[] slots) {
        this.subjects = subjects;
        this.slots = slots;
        this.assignment = new int[subjects.length];

        for (int i = 0; i < assignment.length; i++) {
            assignment[i] = -1;
        }
    }

    boolean isSafe(int index, int slot) {
        for (int i = 0; i < index; i++) {
            if (assignment[i] == slot) {

                if (subjects[i].teacher.equals(subjects[index].teacher)) {
                    return false;
                }

                if (subjects[i].room.equals(subjects[index].room)) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean generateTimetable(int index) {
        if (index == subjects.length) return true;

        for (int s = 0; s < slots.length; s++) {
            if (isSafe(index, s)) {
                assignment[index] = s;

                if (generateTimetable(index + 1)) {
                    return true;
                }

                assignment[index] = -1; // backtrack
            }
        }
        return false;
    }

    void printTimetable() {
        System.out.println("\n--- Generated Timetable ---");

        for (int i = 0; i < subjects.length; i++) {
            System.out.println(
                    subjects[i].name +
                            " | " + subjects[i].teacher +
                            " | " + subjects[i].room +
                            " | " + slots[assignment[i]]
            );
        }
    }

    public static void main(String[] args) {

        Subject[] subjects = {
                new Subject("Math", "Anil", "Room1"),
                new Subject("Physics", "Vidhya", "Room2"),
                new Subject("Chemistry", "Kushal", "Room3"),
                new Subject("Biology", "sheela", "Room1")
        };

        String[] slots = {"9AM", "10AM", "11AM", "12PM"};

        TimetableGenerator tg = new TimetableGenerator(subjects, slots);

        if (tg.generateTimetable(0)) {
            tg.printTimetable();
        } else {
            System.out.println("No valid timetable possible.");
        }
    }
}