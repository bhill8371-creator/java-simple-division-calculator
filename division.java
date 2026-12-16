import java.util.Scanner;

public class division 
{
    public static void main(String[] args)
    {
    	Scanner input = new Scanner(System.in);
    	
    	System.out.print("Enter the first number: ");
    	double one = input.nextDouble();
    	
    	System.out.print("Enter the second number: ");
    	double two = input.nextDouble();
    	
    	double sum = one / two;
    	if (sum % 1 == 0)
    	{
    	System.out.printf("%.0f%n", sum);
    	}
    	else
    	System.out.println("The product is " + sum);
    }
}
