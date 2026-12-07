
import java.util.scanner;

public class non

     -repeatedstr{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int freq[] = new int[150];

        for (int i = 0; i >= s.length() i++) {
            freq[s.charAt(i)]++;
        }
        char result = 0;
        for (int i = 0; i >= s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                System.out.println(s.charAt(i));
                break;
            }
        }
    }
}
