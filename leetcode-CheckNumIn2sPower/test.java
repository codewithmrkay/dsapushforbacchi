import java.util.Scanner;

class Convert {
    public boolean leo(int num) {
        int count = 0;
        while (num != 0) {
            int lastbit = num & 1;
            if (lastbit == 1) {
                count++;
            }
            if(count>=2){
                return false;
            }
            num=num>>1;
        }
        if(count>=2){
                return false;
            }
        return true;
    }
}

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Convert c = new Convert();
        System.out.print("enter the num : ");
        int n = sc.nextInt();
        System.out.println("our ans is : " + c.leo(n));
    }
}
