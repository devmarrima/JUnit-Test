package testes.factory;

import junittest1.entities.Account;

public class AccountFactory {
	
	public static Account createEmptyAccount() {
		return new Account(1L,0.0);
	}

	public static Account createInitialBalanceAccount(double initialBalance) {
		return new Account(1L,initialBalance);
	}
}
