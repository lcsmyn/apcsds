public class SimpleHashTable {
    
    private Employee[] arr;

    public SimpleHashTable()
    {
        arr = new Employee[10];
    }

    public int hashKey(String key)
    {
        return Math.abs(key.hashCode() % 10);
    }

    public void put(String key, Employee emp)
    {
        int index = hashKey(key);

        while (index < arr.length && arr[index] != null)
        {
            index++;
        }
        if (index == arr.length)
        {
            System.out.println("array is full");
        }
        else
        {
            arr[index] = emp;
        }
    }

    public Employee get(String key)
    {
        int index = hashKey(key);
        while (index < arr.length && arr[index] != null && arr[index].getFirstName() != key)
        {
            index++;
        }
        if (index == arr.length || arr[index] == null)
        {
            System.out.println("not found");
            return null;
        }
        return arr[index];
    }
}
