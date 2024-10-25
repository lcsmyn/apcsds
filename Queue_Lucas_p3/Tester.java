import Queue_Lucas_p3.*;
public class Tester {
    public static void main(String[] args) {
        CafeteriaQueue line = new CafeteriaQueue();
        line.addStudent("Lucas", 1, "Freshman");
        line.addStudent("Jeffery", 2, "Freshman");
        System.out.println(line.getQueueSize());
        System.out.println(line.peekNextStudent().getGradeLevel());
        System.out.println(line.serveStudent().getName());
        line.addStudent("Aarav", 3, "Freshman");
        System.out.println(line.peekNextStudent().getID());
        line.addStudent("Kevin", 4, "Sophomore");
        System.out.println(line.serveStudent().getGradeLevel());
        System.out.println(line.getQueueSize());
        line.addStudent("Pascal", 5, "Sophomore");
        System.out.println(line.serveStudent().getName());
        System.out.println(line.peekNextStudent().getID());
        System.out.println(line.getQueueSize());
        line.addStudent("Vihaan", 6, "Freshman");
        System.out.println(line.peekNextStudent().getName());
        line.addStudent("Shaurya", 7, "Sophomore");
        System.out.println(line.serveStudent().getID());
        System.out.println(line.serveStudent().getName());
        System.out.println(line.getQueueSize());
        System.out.println(line.peekNextStudent().getGradeLevel());
    }
}
