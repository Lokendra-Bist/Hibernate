package bista.loken.main;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import bista.loken.dao.AccountDAO;
import bista.loken.dao.AccountDAOImpl;
import bista.loken.entity.Account;
import bista.loken.exception.InsufficientFundsException;

public class UseAccount {
	public static void main(String []args) {
		
		
		Account acc = null;
		AccountDAO dao = new AccountDAOImpl();
		
		int id;
		double bal;
		int choice;
		boolean result;
		
		Scanner sc = new Scanner(System.in);
		
		do {
			System.out.println("Select An Option!");
			System.out.println("\n1. Create Account \n2. Get Account Details \n3. Withdraw Amount \n4. Deposit Amount \n5. Delete Account \n6. Exit");
			choice = sc.nextInt();
			
			switch(choice) {
				case 1: 
					acc = new Account();
					System.out.println("Enter AccountId: ");
					acc.setAccountNo(sc.nextInt());
					System.out.println("Enter Your Name: ");
					acc.setAccountHolderName(sc.next());
					System.out.println("Enter Your Amount: ");
					acc.setBalance(sc.nextDouble());
				
				try {
					result = dao.createAccount(acc);
					if(result) {
						System.out.println("Account Created..!");
					}
				} catch(Exception ex) {
					System.out.println("Cannot Create The Account!");
					ex.printStackTrace();
				}
				break;
				
				case 2: 
					System.out.println("Enter AccountId: ");
					id = sc.nextInt();
					
				
				try {
					acc = dao.getAccountDetails(id);
					if(acc == null) {
						System.out.println("AccountId Not Found..!");
					} else {
						System.out.println(acc);
					}
				} catch(Exception ex) {
					System.out.println("Cannot Read The Account!");
					ex.printStackTrace();
				}
				break;
				
				case 3: 
					System.out.println("Enter AccountId: ");
					id = sc.nextInt();
					System.out.println("Enter Amount To Withdraw: ");
					bal = sc.nextDouble();
				
				try {
					result = dao.updateAccount(id, 'W', bal);
					if(result == true) {
						System.out.println("Account Updated..!");
					} else {
						System.out.println("Cannot Withdraw!");
					}
				} catch(InsufficientFundsException ex) {
					System.out.println("Sorry Transaction Failed: ");
					System.out.println(ex.getMessage());
				} catch(Exception ex) {
					System.out.println("Cannot Update The Account!");
					ex.printStackTrace();
				}
				break;
				
				case 4: 
					System.out.println("Enter AccountId: ");
					id = sc.nextInt();
					System.out.println("Enter Amount To Deposit: ");
					bal = sc.nextDouble();
				
				try {
					result = dao.updateAccount(id, 'D', bal);
					if(result == true) {
						System.out.println("Account Updated..!");
					} else {
						System.out.println("Cannot Deposit!");
					}
				} catch(Exception ex) {
					System.out.println("Cannot Update The Account!");
					ex.printStackTrace();
				}
				break;
				
				case 5: 
					System.out.println("Enter AccountId: ");
					id = sc.nextInt();
				
				try {
					result = dao.closeAccount(id);
					if(result == true) {
						System.out.println("Account Closed!..!");
					} else {
						System.out.println("Cannot Close Account!");
					}
				} catch(Exception ex) {
					System.out.println("Cannot Delete The Account!");
					ex.printStackTrace();
				}
				break;
				
				case 6: 
					System.out.println("Thank You For Using The App!");
					dao.closeResources();
					System.exit(0);
				default:
					System.out.println("Wrong Choice..!!");
			}
		} while(true);
		
	}
}