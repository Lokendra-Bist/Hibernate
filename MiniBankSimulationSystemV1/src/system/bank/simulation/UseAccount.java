package system.bank.simulation;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UseAccount {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		
		cfg.configure();
		
		SessionFactory sf = cfg.buildSessionFactory();
	
		Session sess = null;
		
		Account acc = null;
		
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
					sess = sf.openSession();
					result = createAccount(acc, sess);
					if(result) {
						System.out.println("Account Created..!");
					}
				} catch(Exception ex) {
					System.out.println("Cannot Create The Account!");
					ex.printStackTrace();
				} finally {
					sess.close();
				}
				break;
				
				case 2: 
					System.out.println("Enter AccountId: ");
					id = sc.nextInt();
					
				
				try {
					sess = sf.openSession();
					acc = getAccountDetails(id, sess);
					if(acc == null) {
						System.out.println("AccountId Not Found..!");
					} else {
						System.out.println(acc);
					}
				} catch(Exception ex) {
					System.out.println("Cannot Read The Account!");
					ex.printStackTrace();
				} finally {
					sess.close();
				}
				break;
				
				case 3: 
					System.out.println("Enter AccountId: ");
					id = sc.nextInt();
					System.out.println("Enter Amount To Withdraw: ");
					bal = sc.nextDouble();
				
				try {
					sess = sf.openSession();
					result = updateAccountDetails(id, bal, 'W' ,sess);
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
				} finally {
					sess.close();
				}
				break;
				
				case 4: 
					System.out.println("Enter AccountId: ");
					id = sc.nextInt();
					System.out.println("Enter Amount To Deposit: ");
					bal = sc.nextDouble();
				
				try {
					sess = sf.openSession();
					result = updateAccountDetails(id, bal, 'D' ,sess);
					if(result == true) {
						System.out.println("Account Updated..!");
					} else {
						System.out.println("Cannot Deposit!");
					}
				} catch(Exception ex) {
					System.out.println("Cannot Update The Account!");
					ex.printStackTrace();
				} finally {
					sess.close();
				}
				break;
				
				case 5: 
					System.out.println("Enter AccountId: ");
					id = sc.nextInt();
				
				try {
					sess = sf.openSession();
					result = closeAccount(id, sess);
					if(result == true) {
						System.out.println("Account Closed!..!");
					} else {
						System.out.println("Cannot Close Account!");
					}
				} catch(Exception ex) {
					System.out.println("Cannot Delete The Account!");
					ex.printStackTrace();
				} finally {
					sess.close();
				}
				break;
				
				case 6: 
					System.out.println("Thank You For Using The App!");
					sf.close();
					System.exit(0);
				default:
					System.out.println("Wrong Choice..!!");
			}
		} while(true);
		
	}

	private static boolean closeAccount(int id, Session sess) {
		Transaction tx = sess.beginTransaction();
		Account acc = getAccountDetails(id, sess);
		if(acc == null) {
			tx.commit();
			return false;
		}
		sess.delete(acc);
		tx.commit();
		return true;
	}

	private static boolean updateAccountDetails(int id, double bal, char c, Session sess) throws InsufficientFundsException {
		Transaction tx = sess.beginTransaction();
		Account acc = getAccountDetails(id, sess);
		if(acc == null) {
			tx.commit();
			return false;
		}
		if(c == 'W') {
			if(acc.getBalance() < bal) {
				tx.commit();
				throw new InsufficientFundsException("Balance Too Low");
			}
			acc.setBalance(acc.getBalance() - bal);
		} else {
			acc.setBalance(acc.getBalance() + bal);
		}
		tx.commit();
		return true;
	}

	private static Account getAccountDetails(int id, Session sess) {
		Account acc = sess.get(Account.class, id);
		return acc;
	}

	private static boolean createAccount(Account acc, Session sess) {
		Transaction tx = sess.beginTransaction();
		sess.save(acc);
		tx.commit();
		return true;
	}
}