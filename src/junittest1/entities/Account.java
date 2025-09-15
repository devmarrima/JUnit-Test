package junittest1.entities;

public class Account {

	private Long id;
	private Double balance;

	public static Double DEPOSIT_FEE_PERCENTAGE = 0.02;

	public Account(Long id, Double balance) {
		this.id = id;
		this.balance = balance;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Double getBalance() {
		return balance;
	}

	public void deposit(Double amount) {
		if (amount > 0) {
			amount -= amount * DEPOSIT_FEE_PERCENTAGE;
			balance += amount;
		}

	}

	public void withdrow(Double amount) {
		if (amount > balance) {
			throw new IllegalArgumentException("Not enough balance");
		}
		balance -= amount;
	}

	public Double fullwithdrow() {
		Double aux = balance;
		balance = 0.0;
		return aux;
	}

}
