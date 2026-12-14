import java.util.Scanner;

public class StringBuilder902 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();
        String num2 = sc.next();
        int sum = add(num) * add(num2);
        System.out.println(sum);
        String s = sum + " ";
    }
    public static int add(String num){
        char []a = num.toCharArray();
        int sum = 0;
        for(int i = 0; i < num.length(); i++){
            int ge = a[i] - '0';
            sum = sum * 10 + ge;
        }
        return sum;
    }

}
