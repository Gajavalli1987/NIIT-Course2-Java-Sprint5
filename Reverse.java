
import java.util.Scanner;
class Reverse{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter a String : ");
       String str = sc.nextLine();
       reverse(str);
       System.out.println("Reverse string : " + reverse(str));
    }
    public static String reverse(String in_str)
    {
        if (in_str == null || in_str.length() <= 1)
        {
            return in_str;
        }
        return reverse(in_str.substring(1)) + in_str.charAt(0);
        
        
    }
}