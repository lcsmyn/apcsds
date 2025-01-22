import java.util.*;

public class MyHashMap<K, V> implements Map<K, V> {
    
    private static final int NUM_BUCKETS = 16;
    private LinkedList<MapEntry<K, V>>[] buckets;
    private int size;

    public MyHashMap()
    {
        buckets = new LinkedList[NUM_BUCKETS];
        size = 0;
        
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            buckets[i] = new LinkedList<MapEntry<K, V>>();
        }
    }

    private int toBucketIndex(Object obj)
    {
        return Math.abs(obj.hashCode()) % NUM_BUCKETS;
    }

    public int size()
    {
        return size;
    }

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

    public V put(K key, V value)
    {
        MapEntry<K, V> entry = new MapEntry<K, V>(key, value);
        LinkedList<MapEntry<K, V>> bucket = buckets[toBucketIndex(entry)];

        if (containsKey(key))
        {
            for (int i = 0; i < bucket.size(); i++)
            {
                MapEntry<K, V> currEntry = bucket.get(i);
                if (key.equals(currEntry.getKey()))
                {
                    V returnValue = currEntry.getValue();
                    currEntry.setValue(value);
                    return returnValue;
                }
            }
        }
        bucket.add(entry);
        size++;
        return null;
    }

    public V remove(Object key)
    {
        if (containsKey(key))
        {
            V returnValue = get(key);
            MapEntry<K, V> entry = new MapEntry(key, returnValue);
            LinkedList<MapEntry<K, V>> bucket = buckets[toBucketIndex(entry)];

            for (int i = 0; i < bucket.size(); i++)
            {
                if (key.equals(bucket.get(i).getKey()))
                {
                    bucket.remove(i);
                    size--;
                    return returnValue;
                }
            }
        }
        return null;
    }

    public void clear()
    {
        for (int i = 0; i < NUM_BUCKETS; i++)
        {
            buckets[i] = new LinkedList<MapEntry<K, V>>();
        }
    }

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

    public void putAll(Map<? extends K, ? extends V> m) 
    {
        Set<?> entries = m.entrySet();

        for (Object entry : entries)
        {
            put(((MapEntry<K, V>) entry).getKey(), ((MapEntry<K, V>) entry).getValue());
        }
    }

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
