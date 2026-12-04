import java.util.*;

public class FirstUniqueStream {

    public static void main(String[] args) {
        String input = "abac";
        Map<Character, Integer> freq = new HashMap<>();
        Queue<Character> queue = new LinkedList<>();

        for (char ch : input.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
            queue.offer(ch);

            while (!queue.isEmpty()
                    && freq.get(queue.peek()) > 1) {
                queue.poll();
            }

            System.out.println(
                queue.isEmpty() ? -1 : queue.peek()
            );
        }
    }
}
