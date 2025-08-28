import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Dit Navn?");
        String name = input.nextLine();
        //System.out.println("dit navn er "+ name);
        System.out.println("Dit efternavn?");
        String surname = input.nextLine();
        System.out.println();
        System.out.println("Dit fornavn er " + name + " dit efternavn er " + surname);

    }
}