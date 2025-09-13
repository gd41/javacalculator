import java.util.Scanner;
class Calculator
{
    public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Welcome to the App (Calculator)");
        System.out.println("Press 1 for Addition Operation");
        System.out.println("Press 2 for Substraction Operation");
        System.out.println("Press 3 for Multiplication Operation");
        System.out.println("Press 4 for Division Operation");
        int choice=s.nextInt();
        System.out.println("Enter the First Value");
        int a=s.nextInt();
        System.out.println("Enter the Second Value");
        int b=s.nextInt();
		switch(choice){
			case 1:
			{
				add(a,b);
				break;
			}
			case 2:
			{
				sub(a,b);
				break;
			}
			case 3:
			{
				mul(a,b);
				break;
			}
			case 4:
			{
				div(a,b);
				break;
			}
		}
    }
	
	public static void add(int a,int b){
		int res=a+b;
		System.out.println("The Addition of 2 Number is: "+res);
	}
	public static void sub(int a,int b){
		int res=a-b;
		System.out.println("The Substraction of 2 Number is: "+res);
	}
	public static void mul(int a,int b){
		int res=a*b;
		System.out.println("The Multiply of 2 Number is: "+res);
	}
	public static void div(int a,int b){
		int res=a/b;
		System.out.println("The Division of 2 Number is: "+res);
	}
	
}
