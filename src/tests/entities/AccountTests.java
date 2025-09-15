package tests.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import junittest1.entities.Account;
import testes.factory.AccountFactory;

public class AccountTests {

	@Test
	public void depositShouldIncreaseBalanceWhenPositiveAmount() {
		double amount = 200.0;
		double expectedValue = 196.0;

		Account acc = AccountFactory.createEmptyAccount();
		acc.deposit(amount);

		Assertions.assertEquals(expectedValue, acc.getBalance());

	}

	@Test
	public void depositShouldDoNothingWhenNegativeAmount() {
		double initialBalance = 100.0;
		double amount = -200.0;
		double expetedValue = 100.0;

		Account acc = AccountFactory.createInitialBalanceAccount(initialBalance);
		acc.deposit(amount);
		Assertions.assertTrue(expetedValue == acc.getBalance());

	}

	@Test
	public void fullwithdrowShouldClearBalanceAndReturnFullBalance() {
		double initialBalance = 1000.0;
		double expectedValue = 0.0;
		Account acc = AccountFactory.createInitialBalanceAccount(initialBalance);
		double result = acc.fullwithdrow();

		Assertions.assertTrue(expectedValue == acc.getBalance());
		Assertions.assertTrue(result == initialBalance);
	}

	@Test
	public void withdrowShouldDecreaseBalanceWhenSufficientBalance() {
		Account acc = AccountFactory.createInitialBalanceAccount(1000.0);
		double expectedValue = 300.0;
		acc.withdrow(700.0);
		Assertions.assertEquals(expectedValue, acc.getBalance());

	}

	@Test
	public void withdrowShouldThrowExceptionWhenInsufficientBalance() {

		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			Account acc = AccountFactory.createInitialBalanceAccount(1000.0);
			acc.withdrow(1001.0);
		});
	}

}
