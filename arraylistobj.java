import java.util.ArrayList;
public class arraylistobj {
public static void main(String[] args) {
    ArrayList<Object>list = new ArrayList<>();

    list.add(10);
    list.add("Apple");
    list.add(20);
    list.add("Banana");

    System.out.println("Array List:" + list);
    System.out.println("Get List:" + list.get(2));

    list.set(2, "Orange");
    System.out.println("New Set List:" + list);

    System.out.println("Index of Banana: " + list.indexOf("Banana"));

    list.remove(2);
    System.out.println("Removed List:" + list);
    
}
}