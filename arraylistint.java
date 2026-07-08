import java.util.ArrayList;
public class arraylistint {
public static void main(String[] args) {
    ArrayList<Integer>num = new ArrayList<>();

    num.add(50);
    num.add(60);
    num.add(70);
    num.add(80);
    num.add(90);

    System.out.println("Array List:" + num);
    System.out.println("Get List:" + num.get(2));

    num.set(2, 100);
    System.out.println("New Set List:" + num);

    System.out.println("Index of 80:" + num.indexOf(80));

    num.remove(2);
    System.out.println("Removed List:" + num);
    
}
}