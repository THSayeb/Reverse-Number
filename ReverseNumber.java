import java.util.Scanner;
class ReverseNumber{
    public static void main(String[] args){
        int n, r = 0;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        while(n > 0){
            r = r * 10 + n % 10;
            n /= 10;
        }
        System.out.println(r);
    }
}
