public class HashTester {
    public static void main(String[] args) {
        SimpleHashTable employees = new SimpleHashTable();
        Employee jacob = new Employee("Jacob", "Chung", 102);
        Employee jackson = new Employee("Jackson", "Yue", 139);
        Employee vihaan = new Employee("Vihaan", "Gupta", 143);
        Employee pascal = new Employee("Pascal", "Qin", 162);
        Employee kevin = new Employee("Kevin", "He", 170);
        Employee shaurya = new Employee("Shaurya", "Jain", 191);
        Employee tanay = new Employee("Tanay", "Agarwal", 203);
        Employee tarush = new Employee("Tarush", "Gupta", 223);
        Employee jonathan = new Employee("Jonathan", "Sun",243);
        Employee alvin = new Employee("Alvin", "Siamwalla", 244);
        Employee[] array = {jacob, jackson, vihaan, pascal, kevin, shaurya, tanay, tarush, jonathan, alvin};

        for (int i = 0; i < array.length; i++)
        {
            Employee emp = array[i];
            String fName = emp.getFirstName();
            System.out.println("Employee: " + emp);
            System.out.println("Hash code: " + employees.hashKey(fName));
            employees.put(fName, emp);
        }

        for (int i = 0; i < array.length; i++)
        {
            System.out.println(employees.get(array[i].getFirstName()));
        }


    }
}
