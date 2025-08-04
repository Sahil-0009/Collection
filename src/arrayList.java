import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class arrayList {
    public static void main(String[] args) {
//        List<Integer> list = new ArrayList<>();
        List<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);
        list.add(5);
        System.out.println(list);

        list.add(2,20);
        System.out.println(list);

        List<Integer> list2 = new ArrayList<>();
        list2.add(11);
        list2.add(12);
        System.out.println(list2);
        list.addAll(list2);
        System.out.println(list);

        System.out.println(list.get(1));

        list.remove(1);
        System.out.println(list);

        list.remove(Integer.valueOf(12));
        System.out.println(list);

//        list.clear();
//        System.out.println(list);

        list.set(2,200);
        System.out.println(list);
        System.out.println(list.contains(2));
        for (Integer integer : list) {
            System.out.println("The elements are  " + integer + " ");
        }

        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            Integer integer = iterator.next();
            System.out.println("The elements are  " + integer);
        }


    }
}
