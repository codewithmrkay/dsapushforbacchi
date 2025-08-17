import java.util.Scanner;

class Convert {
    public int leo(int num) {
        int index = 0;
        int result = 0;
        while (num!=0) {
            int lastbit= num&1;
            if(lastbit==0){
              result=result+(int)Math.pow(2, index);
            }
            index++;
            num=num>>1;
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
        System.out.println("our reverse number at base 10 is : " + c.leo(n));
    }
}
