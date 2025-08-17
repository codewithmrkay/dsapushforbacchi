import java.util.Scanner;
class Convert{
    public int leo(int num){
        if(num==0){
            return 1;
        }
        int n =num;
        int mask = 0;
        while (num!=0) {
            mask=mask<<1|1;
            num=num>>1;
        }
        return (~n)&mask;
    }
}

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Convert c = new Convert();
        System.out.print("enter the num : ");
        int n = sc.nextInt();
        System.out.println("our reverse number at base 10 Using Mask : " + c.leo(n));
    }
}
