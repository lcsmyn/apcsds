package Queue_Lucas_p3;
/**
 * The CafeteriaQueue class simulates a cafeteria line.
 * You can add students to the line and serve them, which
 * returns the Student object, and you can also get the
 * length of line and the next student in line.
 * @author Lucas Yuan
 * @version October 25th, 2024
 */
public class CafeteriaQueue 
{
    private ArrayQueue<Student> line;

    /**
     * Constructs CafeteriaQueue class
     */
    public CafeteriaQueue()
    {
        line = new ArrayQueue<Student>();
    }

    /**
     * Adds student with given parameters
     * @param name name of student to add
     * @param studentID student id of student to add
     * @param gradeLevel grade level of student to add
     */
    public void addStudent(String name, int studentID, String gradeLevel)
    {
        Student vihaan = new Student(name, studentID, gradeLevel);
        line.enqueue(vihaan);
    }

    /**
     * serves student and returns their information
     * @return Student at front of the line
     */
    public Student serveStudent()
    {
        return line.dequeue();
    }

    /**
     * @return the next student in line without
     *         returning it
     */
    public Student peekNextStudent()
    {
        return line.peek();
    }

    /**
     * @return the size of the line
     */
    public int getQueueSize()
    {
        return line.size();
    }
}
