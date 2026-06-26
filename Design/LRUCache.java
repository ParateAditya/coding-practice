import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

class LRUCache {

    private Map<Integer , Integer> map;
    private int size ;

    public LRUCache(int capacity) {
        map = new LinkedHashMap<>();
        size = capacity;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            int val =  map.get(key);
            map.remove(key);
            map.put(key , val);
            return val;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            map.remove(key);
            map.put(key, value);
        }else{
            if(map.size() == size){
                int firstKey = map.keySet().iterator().next();
                map.remove(firstKey);
            }
            map.put(key, value);
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */