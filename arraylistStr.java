import java.util.ArrayList;
public class arraylistStr {
public static void main(String[] args) {
    ArrayList<String>Names = new ArrayList<>();

    Names.add("Salman");
    Names.add("Aswin");
    Names.add("Prem");
    Names.add("Sheik");
    Names.add("Adhi");

    System.out.println("Array List:" + Names);
    System.out.println("Get List:" + Names.get(2));

    Names.set(1, "Jayaram");
    System.out.println("New Set List:" + Names);

    System.out.println("Index of Sheik:" + Names.indexOf("Sheik"));

    Names.remove("Adhi");
    System.out.println("Removed List:" + Names);
    
}
}