package AtmWorking;
import java.util.Scanner;
public class Atm {
	public static void main(String[]args) {
		int balance = 100000 ,withdraw,deposit;
		int userId = 1000 ;
		int pin = 123 ;
		Scanner scanner =new Scanner(System.in);
		while(true) {
		System.out.println("ENTER THE ACCOUNT NUMBER :");
		int AccountNumber = scanner.nextInt();
		System.out.println("ENTER THE PASSWORD:");
		int  Password = scanner.nextInt();
		
		if(userId == AccountNumber && pin == Password) {
			while(true) {
            System.out.println("Choose 1 for Withdraw");  
            System.out.println("Choose 2 for Deposit");  
            System.out.println("Choose 3 for Check Balance");  
            System.out.println("Choose 4 for EXIT");  
            System.out.print("Choose the operation you want to perform:");  
            int Choose = scanner.nextInt();
            if (Choose == 1) {
            	System.out.println("ENTER THE WITHDRAW AMOUNT :");
            	 withdraw = scanner.nextInt();
            	 if(balance >= withdraw)  {
            	  balance=balance-withdraw ;
            System.out.println(balance);
            }
            else {
            	System.out.println("Insufficient Balance");
            }}
         else if(Choose ==2) {
            	
            	System.out.println("ENTER THE DEPOSIT AMOUNT :");
            	 deposit = scanner.nextInt();
            	balance= balance+deposit;
System.out.println(balance);
            }
            
            else if (Choose ==3 ) {
            	System.out.println("TOTAL BALANCE :"+balance);
            	
            }
            else if (Choose == 4) {
            	System.out.println("THANKYOU !!!");
            	break;
            	
            }
	
		else {
			System.out.println("INVALID ENTER .");
		}}
            }
		else {
			System.out.println("WRONG ENTER .");
			
		}}

}}