import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

    }

    public static void task1() {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 2, 3, 4, 4, 4, 5));

        HashSet<Integer> uniqueNumbers = new HashSet<>();

        for (Integer number : numbers) {
            uniqueNumbers.add(number);
        }

        System.out.println(uniqueNumbers);
    }

    public static boolean task2() {
        String name = "admin";
        HashSet<String> allowedUsers = new HashSet<>(Arrays.asList("admin", "user1", "guest"));

        return allowedUsers.contains(name);
    }

    public static void task3() {
        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20); // дубликат

        System.out.println(numbers.size());

        numbers.clear();

        System.out.println(numbers.isEmpty());
    }

    public static void task4() {
        HashSet<String> names = new HashSet<>(Arrays.asList("Alice", "Bob", "Charlie", "Diana", "Eve"));

        boolean removed = names.remove("Charlie");

        System.out.println(removed);
        System.out.println(names);
    }

    public static void task5() {
        HashSet<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));

        HashSet<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5));

        set1.addAll(set2);

        System.out.println(set1);
    }

    public static void task6() {
        HashSet<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));

        HashSet<Integer> setB = new HashSet<>(Arrays.asList(3, 4, 6));

        setA.removeAll(setB);

        System.out.println(setA);
    }

    public static void task7() {
        HashSet<Integer> setX = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));

        HashSet<Integer> setY = new HashSet<>(Arrays.asList(3, 4, 6));

        setX.retainAll(setY);

        System.out.println(setX);
    }

    public static void task8() {
        HashSet<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));

        HashSet<Integer> setB = new HashSet<>(Arrays.asList(2, 3));

        if (setA.containsAll(setB)) {
            System.out.println("Set A contains all elements of Set B.");
        } else {
            System.out.println("Set A does NOT contain all elements of Set B.");
        }
    }

    public static void task9() {
        String sentence = "Java is fun and Java is powerful";

        String[] words = sentence.split(" ");

        HashSet<String> uniqueWords = new HashSet<>();

        for (String word : words) {
            uniqueWords.add(word);
        }

        System.out.println(uniqueWords);
    }

    public static void task10() {
        ArrayList<String> words = new ArrayList<>(
                Arrays.asList("Apple", "apple", "APPLE", "Banana", "BANANA")
        );

        HashSet<String> uniqueWords = new HashSet<>();

        for (String word : words) {
            uniqueWords.add(word.toLowerCase());
        }

        System.out.println(uniqueWords);
    }

    public static void task11() {
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println(queue.peek());

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }

    public static void task12() {
        ArrayDeque<String> stack = new ArrayDeque<>();

        stack.push("First");
        stack.push("Second");
        stack.push("Third");

        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }

    public static void task13() {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(2);
        deque.addLast(3);
        deque.addFirst(1);
        deque.addLast(4);

        for (Integer number : deque) {
            System.out.println(number);
        }
    }

    public static void task14() {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        boolean r1 = deque.offerFirst(10);
        boolean r2 = deque.offerLast(20);
        boolean r3 = deque.offerFirst(5);

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        System.out.println(deque);
    }

    public static void task15() {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);

        System.out.println(deque.peek());
        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());

        deque.clear();

        System.out.println(deque.peek());
        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());
    }

    public static void task16() {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.addLast(10);
        deque.addLast(20);
        deque.addLast(30);
        deque.addLast(40);

        System.out.println(deque.poll());
        System.out.println(deque.pollFirst());
        System.out.println(deque.pollLast());
        System.out.println(deque.poll());

        System.out.println(deque.isEmpty());
    }

    public static void task17() {
        ArrayDeque<String> deque = new ArrayDeque<>(
                Arrays.asList("a", "b", "c", "b", "a")
        );

        deque.removeFirstOccurrence("b");
        System.out.println(deque);

        deque.removeLastOccurrence("a");
        System.out.println(deque);
    }

    public static void task18() {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.add(10);
        System.out.println(deque.size());
        System.out.println(deque.isEmpty());

        deque.add(20);
        System.out.println(deque.size());
        System.out.println(deque.isEmpty());

        deque.remove();
        System.out.println(deque.size());
        System.out.println(deque.isEmpty());

        deque.remove();
        System.out.println(deque.size());
        System.out.println(deque.isEmpty());
    }

    public static void task19() {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.add(1);
        deque.add(2);
        deque.add(3);

        deque.clear();

        System.out.println(deque.peek());
        System.out.println(deque.isEmpty());
    }

    public static void task20() {
        String text = "level";

        ArrayDeque<Character> deque = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            deque.addLast(text.charAt(i));
        }

        while (deque.size() > 1) {
            if (!deque.peekFirst().equals(deque.peekLast())) {
                System.out.println(false);
            }
            deque.pollFirst();
            deque.pollLast();
        }

        System.out.println(true);

    }
}
