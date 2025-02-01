import java.nio.channels.FileChannel.MapMode;
import java.util.*;

/**
 * The MyHashMap class implements a map data structure using hashing.
 * It contains methods to get the size of the map, check if it's empty,
 * whether it contains a certain key or value, get the value for a key,
 * put a key-value pair, remove a key, clear the hash map, and get the set
 * of keys, entries, and values.  You can also put all of the entries from
 * one MyHashMap to another.
 * @author Lucas Yuan
 * @version January 24th, 2025
 * @param <K> key type
 * @param <V> value type
 */
public class MyHashMap<K, V> implements Map<K, V> {
    
    private static final int NUM_BUCKETS = 16;
    private LinkedList<MapEntry<K, V>>[] buckets;
    private int size;

    /**
     * Initializes instance variables
     */
    public MyHashMap()
    {
        buckets = new LinkedList[NUM_BUCKETS];
        size = 0;
        
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            buckets[i] = new LinkedList<MapEntry<K, V>>();
        }
    }

    /**
     * Private method for finding hash index
     * @param obj the object to find the bucket of
     * @return the index of the bucket where the object
     * may be found
     */
    private int toBucketIndex(Object obj)
    {
        return Math.abs(obj.hashCode()) % NUM_BUCKETS;
    }

    /**
     * Finds size
     * @return size of the hash map
     */
    public int size()
    {
        return size;
    }

    /**
     * Finds whether map empty
     * @return whether the hash map is empty
     */
    public boolean isEmpty()
    {
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            if (!buckets[i].isEmpty())
            {
                return false;
            }
        }
        return true;
    }

    /**
     * Whether it contains the key
     * @param key to search for
     * @return whether the key is in the hash map
     */
    public boolean containsKey(Object key)
    {
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            LinkedList<MapEntry<K, V>> bucket = buckets[i];
            for (int j = 0; j < bucket.size(); j++)
            {
                if (key.equals(bucket.get(j).getKey()))
                {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Whether it contains value
     * @param value to search for
     * @return whether the value is in the hash map
     */
    public boolean containsValue(Object value)
    {
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            LinkedList<MapEntry<K, V>> bucket = buckets[i];
            for (int j = 0; j < bucket.size(); j++)
            {
                if (value.equals(bucket.get(j).getValue()))
                {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Getting the value
     * @param key the key whose value is to be found
     * @return the value associated with the key, null if key is not present
     */
    public V get(Object key)
    {
        if (containsKey(key))
        {
            for (int i = 0; i < NUM_BUCKETS; i++)
            {
                LinkedList<MapEntry<K, V>> bucket = buckets[i];
                for (int j = 0; j < bucket.size(); j++)
                {
                    MapEntry<K, V> entry = bucket.get(j);
                    if (key.equals(entry.getKey()))
                    {
                        return entry.getValue();
                    }
                }
            }
        }
        return null;
    }

    /**
     * Puts the key-value pair in the map.  Replaces the old value
     * if key is already present
     * @param key the key for the pair to put in
     * @param value the value for the pair to put in
     * @return the old value associated with key if key was already present, null
     *         otherwise
     */
    public V put(K key, V value)
    {
        MapEntry<K, V> entry = new MapEntry<K, V>(key, value);
        // LinkedList<MapEntry<K, V>> bucket = buckets[toBucketIndex(entry)];

        if (containsKey(key))
        {
            for (int i = 0; i < NUM_BUCKETS; i++)
            {
                LinkedList<MapEntry<K, V>> bucket = buckets[i];
                for (int j = 0; j < bucket.size(); j++)
                {
                    MapEntry<K, V> currEntry = bucket.get(j);
                    if (key.equals(currEntry.getKey()))
                    {
                        V returnValue = currEntry.getValue();
                        currEntry.setValue(value);
                        return returnValue;
                    }
                }
            }
        }
        buckets[toBucketIndex(entry)].add(entry);
        size++;
        return null;
    }

    /**
     * Removes the key-value pair with the given key from the map.
     * @param key the key to remove from the map
     * @return the value associated with the key
     */
    public V remove(Object key)
    {
        if (containsKey(key))
        {
            V returnValue = get(key);
            for (int i = 0; i < NUM_BUCKETS; i++)
            {
                LinkedList<MapEntry<K, V>> bucket = buckets[i];
                for (int j = 0; j < bucket.size(); j++)
                {
                    if (key.equals(bucket.get(j).getKey()))
                    {
                        bucket.remove(j);
                        size--;
                        return returnValue;
                    }
                }
            }
        }
        return null;
    }

    /**
     * Clears the entire hash map
     */
    public void clear()
    {
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            buckets[i] = new LinkedList<MapEntry<K, V>>();
        }
    }

    /**
     * Gives set of keys
     * @return a set of all the keys in the hash map
     */
    public Set<K> keySet()
    {
        Set<K> keySet = new HashSet<K>();
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            for (int j = 0; j < buckets[i].size(); j++)
            {
                keySet.add(buckets[i].get(j).getKey());
            }
        }
        return keySet;
    }

    /**
     * Returns set of values
     * @return a set of all the values in the hash map
     */
    public Set<V> values()
    {
        Set<V> valueSet = new HashSet<V>();
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            for (int j = 0; j < buckets[i].size(); j++)
            {
                valueSet.add(buckets[i].get(j).getValue());
            }
        }
        return valueSet;
    }

    /**
     * Gets a set of all entries
     * @return a set of all the entries in the hash map
     */
    public Set<Map.Entry<K, V>> entrySet()
    {
        Set<Map.Entry<K, V>> entrySet = new HashSet<Map.Entry<K, V>>();
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            for (int j = 0; j < buckets[i].size(); j++)
            {
                entrySet.add(buckets[i].get(j));
            }
        }
        return entrySet;
    }

    /**
     * puts all entries from one map to another
     * @param m the map to copy all of the key-value pairs to
     * Puts all of the key value pairs from m into this hash map.
     * Keys which already values have their values overwritten
     */
    public void putAll(Map<? extends K, ? extends V> m) 
    {
        Set<?> entries = m.entrySet();

        for (Object entry : entries)
        {
            put(((MapEntry<K, V>) entry).getKey(), ((MapEntry<K, V>) entry).getValue());
        }
    }

    /**
     * returns string value
     * @return the string value of this hash map
     */
    public String toString()
    {
        String s = "";
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            s += i + ": " + buckets[i] + " ";
        }
        return s;
    }

}