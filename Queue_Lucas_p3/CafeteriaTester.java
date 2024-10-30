import Queue_Lucas_p3.*;

/**
 * The CafeteriaTester class tests the CafeteriaQueue class
 * by creating a line, adding several students, and serving/peeking
 * until the line is empty.
 * @author Lucas Yuan
 * @version October 25th, 2024
 */
public class CafeteriaTester {
    public static void main(String[] args) {
        CafeteriaQueue line = new CafeteriaQueue();
        line.addStudent("Kevin", 311543, "Sophomore");
        line.addStudent("Shaurya", 311544, "Sophomore");
        line.addStudent("Tarush", 311545, "Sophomore");
        line.addStudent("Pascal", 311546, "Sophomore");
        line.serveStudent();
        line.addStudent("Pascal", 311546, "Sophomore");
        line.addStudent("Vihaan", 309543, "Sophomore");
        line.addStudent("Jeffery", 309544, "Sophomore");
        line.addStudent("Aarav", 309545, "Sophomore");
        line.addStudent("Andrew", 309546, "Sophomore");
        while (!(line.getQueueSize() == 1))
        {
            Student firstStudent = line.serveStudent();
            Student nextStudent = line.peekNextStudent();
            System.out.println(firstStudent.getName() + " " + firstStudent.getID() + " " + firstStudent.getGradeLevel());
            System.out.println(nextStudent.getName() + " " + nextStudent.getID() + " " + nextStudent.getGradeLevel());
            System.out.println(line.getQueueSize());
        }
        Student firstStudent = line.serveStudent();
        System.out.println(firstStudent.getName() + " " + firstStudent.getID() + " " + firstStudent.getGradeLevel());
        System.out.println(line.getQueueSize());
    }
}
