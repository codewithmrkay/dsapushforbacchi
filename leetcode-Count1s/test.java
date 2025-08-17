import java.util.Scanner;
public class test {
    public static int count(int n){
        int count = 0;
        while (n!=0) {
            int lastdigit = n&1;
            if(lastdigit==1){
                count++;
            }
            n=n>>1;
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println("Enter the Number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("No of 1s is : "+count(num));
    }
}
