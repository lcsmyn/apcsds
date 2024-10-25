package Queue_Lucas_p3;
/**
 * The Student class describes a student with fields of 
 * name, student ID, and grade level (Freshman, Sophomore,
 * Junior, Senior).  It will be used for a cafeteria Queue
 * class
 * @author Lucas Yuan
 * @version October 25th, 2024
 */
public class Student
{
    private String name;
    private int studentID;
    private String gradeLevel;

    /**
     * Constructs Student object
     * @param myName name of student
     * @param myStudentID student ID of the student
     * @param myGradeLevel grade level of the student
     */
    public Student(String myName, int myStudentID, String myGradeLevel)
    {
        name = myName;
        studentID = myStudentID;
        gradeLevel = myGradeLevel;
    }

    /**
     * @return name of student
     */
    public String getName()
    {
        return name;
    }

    /**
     * @return student ID
     */
    public int getID()
    {
        return studentID;
    }

    /**
     * @return grade level of student
     */
    public String getGradeLevel()
    {
        return gradeLevel;
    }
}