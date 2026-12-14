import java.util.Random;
import java.util.Scanner;

public class StringBuilderday901 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int num = sc.nextInt();

        String s = zimu(num-1);
        int nu = r.nextInt(10);
        String s1 = nu + "";
        String s2 = s + s1;
        s2 = weizhi(s2);
        System.out.println(s2);

    }
    public static String zimu(int num){
        char []s = new char[52];
        Random r = new Random();
        StringBuilder c = new StringBuilder();
        for (int i = 0; i < 52; i++) {
            if(i < 26)
            s[i] = (char)('a' + i);
            else
                s[i] = (char)('A' + (i - 26));
        }


        for(int j = 0; j < num; j++) {
            int nu = r.nextInt(52);
            c.append(s[nu]);
        }
        return c.toString();
    }
    public static String weizhi(String s){
        Random r = new Random();
        int nu = r.nextInt(s.length());
        char [] a = s.toCharArray();
        char temp = ' ';
        temp = a[s.length()-1];
        a[s.length()-1] = a[nu];
        a[nu] = temp;
        return new String(a);
    }
}
