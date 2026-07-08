import java.util.LinkedList;
public class prob3 {
public static void main(String[] args) {
    LinkedList<String>Songs = new LinkedList<>();

    Songs.add("Song1");
    Songs.add("Song2");
    Songs.add("Song3");
    Songs.add("Song4");
    Songs.add("Song5");

    System.out.println("PlayList:" + Songs);
    Songs.removeFirst();
    Songs.addLast("Song6");
    Songs.set(2, "Song7");

    System.out.println("New List:" + Songs);
    
}
}