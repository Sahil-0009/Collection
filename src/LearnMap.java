import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class LearnMap {
    public static void main(String[] args) {
//        Map<String, Integer> nums = new HashMap<>();
        Map<String, Integer> nums = new TreeMap<>();
        nums.put("a", 1);
        nums.put("b", 2);
        nums.put("c", 3);
        nums.put("d", 4);
        nums.put("e", 5);
        System.out.println(nums);

        if (!nums.containsKey("a")) {
            nums.put("a", 1);
        }

        nums.putIfAbsent("a", 2);
        System.out.println(nums);

//        for (String key : nums.keySet()) {
//            System.out.println(key + " " + nums.get(key));
//        }

        for(Map.Entry<String, Integer> entry : nums.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());

        }


    }
}
