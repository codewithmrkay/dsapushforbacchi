import java.util.Arrays;
import java.util.Scanner;
public class test {
    public static int[] count(int n){
        int[] arr = new int[n+1]; 
        arr[0] = 0;
        for(int i = 1; i <=n; i++){
            int currentNum = i; 
            int count = 0;            
            while (currentNum != 0) {
                int lastdigit = currentNum & 1;
                if(lastdigit == 1){
                    count++;
                }
                currentNum = currentNum >> 1;
            }
            arr[i] = count;
        }

        return arr;
    }
    
    public static void main(String[] args) {
        System.out.println("Enter a number to run the program. The program will print the bit count for numbers 1 to 5.");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt(); 
        int[] resultArray = count(num);
        System.out.println(Arrays.toString(resultArray));
    }
}