import java.util.Scanner;

public class Q2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch;

        while (true) {
            System.out.print("Enter a character (or # to stop): ");
            String input = sc.next();
            ch = input.charAt(0);

            if (ch == '#') {
                System.out.println("Program stopped.");
                break;
            }
            char lower = Character.toLowerCase(ch);

            switch (lower) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    System.out.println("Vowel");
                    break;
                default:
                    if (Character.isLetter(ch)) {
                        System.out.println("Consonant");
                    } else {
                        System.out.println("Not a letter");
                    }
            }
        }
    }
}
