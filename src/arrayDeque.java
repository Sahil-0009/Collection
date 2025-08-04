import java.util.ArrayDeque;

public class arrayDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> a = new ArrayDeque<>();
        a.offer(1);
        a.offer(3);
        a.offer(2);
        a.offer(4);
        a.offerFirst(12);
        a.offerLast(13);
        System.out.println(a);

        System.out.println(a.pollFirst());
        System.out.println(a.pollLast());
        System.out.println(a.peekFirst());
        System.out.println(a.peekLast());
        System.out.println(a.size());
        System.out.println(a);

    }
}
