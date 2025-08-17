import java.util.Scanner;
class Convert {
    public void leo(int num) {
        int ans = 0;
        int index = 0;
        while (num != 0) {
            int lastdigit = num % 10;
            if (lastdigit == 1) {
                ans = ans + (int) Math.pow(2, index);
            }
            index++;
            num = num / 10;
        }
        System.out.println("ous Decimal number is : " + ans);
    }
}

public class test {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Convert c  = new Convert();        
        System.out.print("enter the Binary num : ");
        int n = sc.nextInt();
        c.leo(n);
    }
}
