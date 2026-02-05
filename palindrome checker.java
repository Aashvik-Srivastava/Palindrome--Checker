import java.util.Scanner;
public class Palindrome
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    System.out.print("enter a string");
        String s = sc.nextLine();
        String reserved ="";
        for (int i=s.length()-1;i >=0;i--)
        {
            reserved = reserved + s.charAt(i);
        }
        if(s.equals(reserved)){

        System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

    }
}