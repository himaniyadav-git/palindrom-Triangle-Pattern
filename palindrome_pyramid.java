package palindromeTriangle;
import java.util.Scanner;

public class palindrome_pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows : ");
        int row = sc.nextInt();

        palindrome_pyramid_pttrn(row);
    }
    public static void palindrome_pyramid_pttrn(int n){
        int k;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=2*(n-i);j++)
                System.out.print(" ");
            for(k=i;k>=1;k--)
                    System.out.print(k+" ");
            for(int l=2;l<=i;l++)
                System.out.print(l+" ");
            System.out.println();
            }
            
        
    }
}
