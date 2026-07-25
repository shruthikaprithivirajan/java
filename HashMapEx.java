import java.util.HashMap;
import java.util.Map;
public class HashMapEx{
    public static void main(String[] args){
        Map<Integer,String> map=new HashMap<>();
        map.put(101,"girl");
        map.put(102,"yoga");
        map.put(103,"suji");
        System.out.println(map.keySet());
        System.out.println(map.values());
        map.containsKey(101);
        map.containsValue("girl");
        System.out.println(map.get(102)); 
        
        for(Integer i:map.keySet()){
            System.out.println(i+"->"+map.get(i));
        }
        System.out.println("Using EntrySet");
        for(Map.Entry<Integer,String> entry:map.entrySet()){
            System.out.println(entry.getKey()+"->"+entry.getValue());
        }    
    
    }


}