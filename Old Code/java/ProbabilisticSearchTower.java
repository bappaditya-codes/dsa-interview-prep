
import java.util.Random;

public class Probabilistic search Tower {

    private static final int MAX_LEVEL = 16;
    private static final double PROBABILITY = 0.5;

    static class Node {
        int value;
        Node[] forward;

        Node(int value, int level) {
            this.value = value;
            forward = new Node[level + 1];
        }
    }

    private final Node head = new Node(-1, MAX_LEVEL);
    private int currentLevel = 0;
    private final Random random = new Random();

    private int randomLevel() {
        int level = 0;

        while (random.nextDouble() < PROBABILITY &&
               level < MAX_LEVEL) {
            level++;
        }

        return level;
    }

    public boolean search(int target) {
        Node current = head;

        for (int i = currentLevel; i >= 0; i--) {
            while (current.forward[i] != null &&
                   current.forward[i].value < target) {
                current = current.forward[i];
            }
        }

        current = current.forward[0];

        return current != null && current.value == target;
    }

    public void insert(int value) {
        Node[] update = new Node[MAX_LEVEL + 1];
        Node current = head;

        for (int i = currentLevel; i >= 0; i--) {
            while (current.forward[i] != null &&
                   current.forward[i].value < value) {
                current = current.forward[i];
            }

            update[i] = current;
        }

        current = current.forward[0];

        if (current != null && current.value == value) return;

        int level = randomLevel();

        if (level > currentLevel) {
            for (int i = currentLevel + 1; i <= level; i++) {
                update[i] = head;
            }
            currentLevel = level;
        }

        Node node = new Node(value, level);

        for (int i = 0; i <= level; i++) {
            node.forward[i] = update[i].forward[i];
            update[i].forward[i] = node;
        }
    }

    public void delete(int value) {
        Node[] update = new Node[MAX_LEVEL + 1];
        Node current = head;

        for (int i = currentLevel; i >= 0; i--) {
            while (current.forward[i] != null &&
                   current.forward[i].value < value) {
                current = current.forward[i];
            }
            update[i] = current;
        }

        current = current.forward[0];

        if (current == null || current.value != value) return;

        for (int i = 0; i <= currentLevel; i++) {
            if (update[i].forward[i] != current) break;
            update[i].forward[i] = current.forward[i];
        }

        while (currentLevel > 0 &&
               head.forward[currentLevel] == null) {
            currentLevel--;
        }
    }

    public static void main(String[] args) {
        ProbabilisticSearchTower skipList =
                new ProbabilisticSearchTower();

        skipList.insert(10);
        skipList.insert(30);
        skipList.insert(20);

        System.out.println(skipList.search(20));

        skipList.delete(20);

        System.out.println(skipList.search(20));
    }
}
