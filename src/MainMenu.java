import java.util.Scanner;

public class MainMenu{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter your choose:");
		System.out.println("1 for Arthimetic Opertor");
		System.out.println("2 for Leap Year");
		System.out.println("3 for Odd-Even");
		System.out.println("0 for  Exit");
Scanner in = new Scanner(System.in);
		int no = in.nextInt();
	if 	(no ==1) {
		System.out.println("Arthimetic Opertor");
		System.out.println("Enter your choose for Arthimetic Opertor:");
		System.out.println("1 for Addition");
		System.out.println("2 for Substration");
		System.out.println("3 for Multiply");
		System.out.println("4 for Divide");
	
int i= in.nextInt();
		int a=in.nextInt();
		int b =in.nextInt();
		if(i==1) {
		System.out.println(a+b);
		}
		else if (i==2) {
		System.out.println(a-b);
		}
		else if (i==3) {
		System.out.println(a*b);
		}
		else if (i==4) {
		System.out.println(a/b);
		}
		else {
			System.out.println("Thank You !!!");
		}
	}
			
			else if  (no ==2) {
				System.out.println("Leap Year");
				System.out.println("Enter your choose for Leap Year:");
				System.out.println("1 for Leap Year");
				System.out.println("2 for to find the Leap Year between the range");
				System.out.println("0 for Exit");
			
				int z=in.nextInt();
				int year = in.nextInt();
				if (z==1) {
				if (year % 4==0) {
					System.out.println("LeapYear");
					}
					else {
					System.out.println("Not a Leap Year");
					}
				}
				else if (z==2){
					printLeapYearsInRange(year, year);
				}
	
			        }
			else if (no ==3) {
				System.out.println("Odd-Even");
				int Number = in.nextInt();
				
				if(Number%2==0) {
					System.out.println("Number is even");
				}
				else if (Number %2!=0) { 
					System.out.println("Numberis odd");
						
					
				}
				else if (no==0){
					System.out.println("THANK YOU !!!");
				}
				else {
					System.out.println("BYE !!!!!!");
				}
			}

	
				}
		
		

	private static boolean isLeapYear(int year) {
    	if (year % 4==0) {
    	System.out.println("LeapYear");
    	}
    	else {
    	System.out.println("No Leap Year");
    	}
		return false;
	}
	 public static void printLeapYearsInRange(int startYear, int endYear) {
		 Scanner sc = new Scanner (System.in);
		 System.out.println("Enter Startt Year");
		 startYear=sc.nextInt();
		 System.out.println("Enter End year");
		 endYear= sc.nextInt();
	        if (startYear > endYear) {
	            System.out.println("Invalid range. Start year should be less than or equal to end year.");
	            return;
	        }

	        System.out.println("Leap years between " + startYear + " and " + endYear + ":");
	        for (int year = startYear; year <= endYear; year++) {
	            if (isLeapYear(year)) {
	                System.out.println(year);
	            }
	        }
	    }
	}
