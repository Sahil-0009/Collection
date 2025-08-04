import java.util.*;

public class CollectionDemo {
    public static void main(String[] args) {
//        Collection values = new ArrayList();

        List<Integer> values = new ArrayList<Integer>();
        values.add(403);
        values.add(107);
        values.add(309);
//        System.out.println(values);
//        Iterator iterator = values.iterator();
//        while (iterator.hasNext()) {
//            System.out.println(iterator.next());
//        }
        Comparator<Integer> c = (Integer o1, Integer o2) ->
        {
//                return o1.compareTo(o2);
                if(o1%100 > o2%100){
                    return 1;
                }else{
                    return -1;
                }

        };

        Collections.sort(values, c);
        for(Integer o : values){
            System.out.println(o);
        }

    }
}
