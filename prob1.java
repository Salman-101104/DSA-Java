import java.util.ArrayList;
public class prob1 {
    public static void main(String[] args) {
        ArrayList<Integer>num = new ArrayList<>();

        num.add(20);
        num.add(40);
        num.add(60);
        num.add(80);
        num.add(90);
        num.add(110);

        System.out.println("Array List:" + num);

        System.out.println("Highes Mark:" + num.get(5));

        num.set(0, 50);
        System.out.println("New Set List:" + num);

        num.remove(2);
        System.out.println("Removed List:" + num);

        System.out.println("Final List:" + num);

    }
}
