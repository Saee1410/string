import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        char arr[] = {'a', 'b', 'c', 'd'};
        String str = "abcd";
        String str2 = new String("xyz");


        Scanner sc = new Scanner(System.in);
        String name;
       // name = sc.next();//take word
        name = sc.nextLine();//take wholeline
        System.out.println(name);
        String fullName = "Saee bhosale";
        System.out.println(fullName.length());
    }
}
