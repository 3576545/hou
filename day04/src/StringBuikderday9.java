import java.util.Random;
import java.util.Scanner;

public class StringBuikderday9 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(bian(s));
    }
    public static String bian(String s){
        char [] arr = s.toCharArray();
        Random r = new Random();
        for(int i = 0; i < arr.length; i++){
            int index = r.nextInt(arr.length);
            char temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }
        String result = new String(arr);
        return result;
    }
}
