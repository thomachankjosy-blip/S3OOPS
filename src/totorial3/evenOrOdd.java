package totorial3;
import java.util.Scanner;

public class evenOrOdd {

	    public static void main(String[] args)
	    {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter n: ");
	        int n = sc.nextInt();

	        int a[] = new int[n];
	        int even = 0, odd = 0;

	        System.out.println("Enter elements:");
	        for(int i = 0; i < n; i++)
	        {
	            a[i] = sc.nextInt();

	            if(a[i] % 2 == 0)
	                even++;
	            else
	                odd++;
	        }

	        System.out.println("Number of even elements = " + even);
	        System.out.println("Number of odd elements = " + odd);
	    }
	}


