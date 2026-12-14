import java.util.Scanner;

public class Stringday9 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();
        int count = a.length();
        boolean c = false;
        while(count > 0){
            a = bian(a);
            if(a.equals(b)){
                c = true;
                break;
            }
            count--;
        }
        if(c){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }

    }
    public static String bian(String s){
        StringBuilder m = new StringBuilder();
        String b = s.substring(1);

        char c = s.charAt(0);

        return b + c;
    }

}
