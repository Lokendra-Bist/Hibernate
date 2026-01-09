package bista.loken.dao;

import bista.loken.entity.Account;
import bista.loken.exception.InsufficientFundsException;

public interface AccountDAO {
	public abstract boolean createAccount(Account obj);
	
	public abstract Account getAccountDetails(int acctid);
	
	public abstract boolean updateAccount(int id, char tr, double amt) throws InsufficientFundsException;
	
	public abstract boolean closeAccount(int acctid);
	
	public abstract void closeResources();
}