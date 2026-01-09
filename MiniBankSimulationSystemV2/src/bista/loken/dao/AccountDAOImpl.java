package bista.loken.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import bista.loken.entity.Account;
import bista.loken.exception.InsufficientFundsException;
import bista.loken.util.HibernateUtils;

public class AccountDAOImpl implements AccountDAO {

	@Override
	public boolean createAccount(Account obj) {
		Session sess = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = sess.beginTransaction();
		sess.save(obj);
		tx.commit();
		sess.close();
		return true;
	}

	@Override
	public Account getAccountDetails(int acctid) {
		Session sess = HibernateUtils.getSessionFactory().openSession();
		Account acc = (Account)sess.get(Account.class, acctid);
		return acc;
	}

	@Override
	public boolean updateAccount(int id, char tr, double amt) throws InsufficientFundsException{
		Session sess = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = sess.beginTransaction();
		Account acc = getAccountDetails(id);
		
		if(acc == null) {
			tx.commit();
			return false;
		}
		
		if(tr == 'W') {
			if(acc.getBalance() < amt) {
				tx.commit();
				throw new InsufficientFundsException("Balance Too Low!!");
			}
			acc.setBalance(acc.getBalance() - amt);
		}
		else {
			acc.setBalance(acc.getBalance() + amt);
		}
		sess.update(acc);
		tx.commit();
		sess.close();
		return true;
	}

	@Override
	public boolean closeAccount(int acctid) {
		Session sess = HibernateUtils.getSessionFactory().openSession();
		Transaction tx = sess.beginTransaction();
		Account acc = getAccountDetails(acctid);
		
		if(acc == null) {
			tx.commit();
			return false;
		}
		
		sess.delete(acc);
		tx.commit();
		sess.close();
		return true;
	}

	public void closeResources() {
		HibernateUtils.closeSessionFactory();
	}

}
