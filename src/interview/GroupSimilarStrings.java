package interview;

import java.util.*;

public class GroupSimilarStrings {
    public static void main(String[] args) {
        String[] arr = { "abcd", "java", "dcba", "ajav", "xyz", "epam", "pame", "aepm" };
        Map<String, List<String>> grouped = new HashMap<>();

        for (String str : arr) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            grouped.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        for (List<String> group : grouped.values()) {
            if (group.size() > 1) {
                System.out.println(group);
            }
        }
    }
}
