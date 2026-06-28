package arryList;

import java.util.ArrayList;

public class ArrayListDemo1 {
    public static void main(String[] args){
        ArrayList<Object> list=new ArrayList<>();
        list.add("java");
        list.add("java2");
        list.add("java3");
        list.add(34);
        list.add(5.5);
        list.add(true);
        System.out.println(list);

        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println(list.get(3));
        System.out.println(list.get(4));
        System.out.println(list.get(5));

        System.out.println("--------------------");
        for(int i=0; i<list.size(); i++){
            System.out.println(list.get(i));
        }

        System.out.println(list.remove(2));
        System.out.println(list);
        System.out.println(list.remove("张三"));
        System.out.println(list);

        list.set(0,"java4");
        System.out.println(list);
    }
}
