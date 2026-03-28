package Interview_Java.ConsistentHashing;

import java.util.SortedMap;
import java.util.TreeMap;

// hash("Node_A_0") → 120
// hash("Node_B_1") → 450
// hash("Node_C_2") → 900

class ConsistentHashing{
    private TreeMap<Integer,String> hashRingMap = new TreeMap<>();
    int replicas;
    
    public ConsistentHashing(int _replicas){
        this.replicas = _replicas;
    }
    
    public ConsistentHashing(){
        this(50); 
    }
    
    public int computeHash(String node){
        return node.hashCode();
    }
    
    public void addServer(String node){
        for(int i=0;i<replicas;i++){
            int hashValue = computeHash(node + '_' + i);
            hashRingMap.put(hashValue,node);
        }
    }
    
    public void removeServer(String node){
        for(int i=0;i<replicas;i++){
            int hashValue = computeHash(node + '_' + i + '_' + System.nanoTime());
            hashRingMap.remove(hashValue);
        }
    }
    
    public String getNodeValueForHashKey(String key){ // Find the Node Name that stores the key
        if(hashRingMap.isEmpty()) return null;
        
        // will try to find the nearest Node hashKey from ring from the key being input
        int hashValue = computeHash(key);
        SortedMap<Integer,String> map = hashRingMap.tailMap(hashValue);
        
        int keyOfNode = map.isEmpty() ? hashRingMap.firstKey() : map.firstKey();
        
        return hashRingMap.get(keyOfNode); // This gives us the node value
    }
}

class Main {
    public static void main(String[] args) {
        ConsistentHashing chash = new ConsistentHashing();
        
        // Add Nodes
        chash.addServer("Server1");
        chash.addServer("Server2");
        chash.addServer("Server3");
        
        String[] keys = {"key1", "key2", "key3", "key4"};
        for(String key : keys){
           String node =  chash.getNodeValueForHashKey(key);
           System.out.println("The Key that is being added is "+ key + "is Associated with Server" + node); 
        }
    }
}
