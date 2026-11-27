package casestudy;

public class PaymentImpl {

	public static void main(String[] args) {
		Payment upi = new UPIPayment();
		Payment card = new CreditCardPayment();
		Payment bank = new NetBankingPayment();

		upi.makePayment();
		upi.displayMessage();
		System.out.println("**********************");
		card.makePayment();
		card.displayMessage();
		System.out.println("**********************");
		bank.makePayment();
		bank.displayMessage();

	}

}
