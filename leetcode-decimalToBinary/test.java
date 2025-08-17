import java.util.Scanner;

public class test {
    public static void leo(int num){
        String ans = "";
        while (num!=0) {
            int lastdigit=num&1;
            ans=lastdigit+ans;
            num=num>>1;
        }
        System.out.println("ous binary number is : "+ans);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the decimal num : ");
        int n = sc.nextInt();
        leo(n);
    }
}
