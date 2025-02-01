import java.util.*;
/**
* The MyHashSet class is a generic class that stores values of type E
* in a set data structure using hash.  It contains functionality to 
* check of an element is in the set, to add and remove from the set,
* and an iterator to iterate through the set (hasNext, next, and remove).
* @author Lucas Yuan
* @version January 22, 2025
* @param <E> the type of elements
*/
public class MyHashSet<E>
{
    private static final int NUM_BUCKETS = 5;
    private LinkedList<E>[] buckets;
    private int size;

    /**
     * Initializes instance variables and sets all the buckets to 
     * empty linked lists.
     */
    public MyHashSet()
    {
        buckets = new LinkedList[NUM_BUCKETS];
        size = 0;

        for (int i = 0; i < buckets.length; i++)
        {
            buckets[i] = new LinkedList<E>();
        }
    }

    /**
     * Finds hash bucket index
     * @param obj the object to find the bucket of
     * @return the index of the bucket where the object
     * may be found
     */
    private int toBucketIndex(Object obj)
    {
        return Math.abs(obj.hashCode()) % NUM_BUCKETS;
    }

    /**
     * Returns size
     * @return the size of the hash set.
     */
    public int size()
    {
        return size;
    }

    /**
     * Check if contains object
     * @param obj object to check if the set contains
     * @return whether the object is in the set
     */
    public boolean contains(Object obj)
    {
        int index = toBucketIndex(obj);
        if (buckets[index] == null)
        {
            return false;
        }
        boolean found = false;
        for (int i = 0; i < buckets[index].size(); i++)
        {
            if (buckets[index].get(i) == obj)
            {
                found = true;
            }
        }
        return found;
    }

    /**
     * Adds to hash set
     * @param obj object to add to hash set
     * @return true if the object is not in the set (in which case it adds it to the set)
     * and false if the object is in the set
     */
    public boolean add(E obj)
    {
        if (!contains(obj))
        {
            int index = toBucketIndex(obj);
            buckets[index].add(obj);
            size++;
            return true;
        }
        else
        {
            return false;
        }
    }

    /**
     * Removes object
     * @param obj object to remove from hash set
     * @return true if the object is in the set (in which case it removes it from the set)
     * and false if the object is not in the set
     */
    public boolean remove(Object obj)
    {
        if (contains(obj))
        {
            LinkedList<E> bucket = buckets[toBucketIndex(obj)];
            bucket.remove(obj);
            size--;
            return true;
        }
        else
        {
            return false;
        }
    }

    /**
     * Returns iterator
     * @return an iterator for this hash set
     */
    public Iterator iterator()
    {
        return new MyHashSetIterator();
    }

    /**
     * Returns string form
     * @return the string form of the hash set
     */
    public String toString()
    {
        String s = "";
        for (int i = 0; i < buckets.length; i++)
        {
            if (buckets[i].size() > 0)
            {
                s += i + ":" + buckets[i] + " ";
            }
        }
        return s;
    }
    /**
     * Inner class that implements an iterator for the hash set
     */
    private class MyHashSetIterator implements Iterator<E>
    {
        private int nextIndex;
        private ArrayList<E> ordered;

        /**
         * Constructor.  Initializes instance variables.
         */
        public MyHashSetIterator()
        {
            nextIndex = 0;
            ordered = new ArrayList<E>();
            for (int i = 0; i < NUM_BUCKETS; i++)
            {
                LinkedList<E> bucket = buckets[i];
                if (bucket != null)
                {
                    for (int j = 0; j < bucket.size(); j++)
                    {
                        ordered.add(bucket.get(j));
                    }
                }
            }
        }

        /**
         * Returns if iterator has next element
         * @return if the iterator has a next element
         */
        public boolean hasNext()
        {
            if (nextIndex == ordered.size())
            {
                return false;
            }

            return true;
        }

        /**
         * Moves the iterator to the next element
         * @return the value previously right ahead of the cursor
         */
        public E next()
        {
            E returnValue = (E) ordered.get(nextIndex);

            if (!hasNext())
            {
                throw new RuntimeException("at the end of the iterator");
            }

            nextIndex++;
            return returnValue;
            //(You will need to promise the return value is of type E.)
        }

        /**
         * Removes the element currently right behind the cursor.
         */
        public void remove()
        {
            if (nextIndex == 0)
            {
                throw new RuntimeException("at the start of the list");
            }
    
            MyHashSet.this.remove(ordered.get(nextIndex-1));
            ordered.remove(nextIndex-1);
            nextIndex--;
        }
    }
}