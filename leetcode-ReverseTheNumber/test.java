import java.util.Scanner;
class Convert {
    public int leo(int num) {
        int result = 0;
        while (num != 0){
            int lastdigit = num % 10;
            if (result < Integer.MIN_VALUE/10 || result > Integer.MAX_VALUE/10) {
                return 0;
            }
            result = result * 10 + lastdigit;
            num = num / 10;
        }
        return result;
    }
}

public class test {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Convert c = new Convert();
        System.out.print("enter the num : ");
        int n = sc.nextInt();
        System.out.println("our reverse num is : " + c.leo(n));
    }
}
