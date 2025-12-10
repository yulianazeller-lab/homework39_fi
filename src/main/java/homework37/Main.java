package homework37;

import java.util.*;

public class Main {
    public static List<Integer> getUniqueElements(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();
        for (Integer num : numbers) {
            if (!result.contains(num)) {
                result.add(num);
            }
        }
        return result;
    }
    public static Map<String, Integer> mergeMaps(Map<String, Integer> map1, Map<String, Integer> map2) {
        Map<String, Integer> result = new HashMap<>(map1);
        for (String key : map2.keySet()) {
            int value = map2.get(key);
            if (result.containsKey(key)) {
                result.put(key, result.get(key) + value);//додала вручну значення
            } else {
                result.put(key, value);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        // Перевіряю, чи фільтрується список
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5, 5, 4, 3, 2, 1, 0);
        System.out.println(getUniqueElements(input));

        // Перевіряю, чи додаються значення, якшо ключ повторюється
        Map<String, Integer> map1 = new HashMap<>();
        map1.put("a", 3);
        map1.put("b", 8);
        map1.put("c", 10);

        Map<String, Integer> map2 = new HashMap<>();
        map2.put("b", 2);
        map2.put("c", 7);

        System.out.println(mergeMaps(map1, map2));
    }


}
