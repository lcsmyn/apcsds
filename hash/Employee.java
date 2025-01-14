public class Employee {

    private String firstName;
    private String lastName;
    private int id;

    public Employee(String myFirstName, String myLastName, int myId)
    {
        firstName = myFirstName;
        lastName = myLastName;
        id = myId;
    }

    public String getFirstName()
    {
        return firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public int getId()
    {
        return id;
    }

    public void setFirstName(String myFirstName)
    {
        firstName = myFirstName;
    }

    public void setLastName(String myLastName)
    {
        lastName = myLastName;
    }

    public void setId(int myId)
    {
        id = myId;
    }

    public String toString()
    {
        return firstName + " " + lastName + " " + id;
    }
}