import java.util.LinkedHashMap;
import java.util.Map;

class FirstNonRepeating {
    public static void main(String[] args) {

        String input = "swiss";

        // Maintain insertion order
        Map<Character, Integer> map = new LinkedHashMap<>();

        // Count frequency of each character
        for (char c : input.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Find first character with count = 1
        boolean found = false;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("None");
        }
    }
}
