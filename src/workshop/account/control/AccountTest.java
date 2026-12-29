package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		// try/catch 구문 선언
		try {
			// Account 객체생성
			System.out.println("Account 객체생성");
			Account account = new Account();

			// 고객번호 : "A1100", 계좌번호: "221-22-3477", 잔액: 100000
			account.setCustId("A1100");
			account.setAcctId("221-22-3477");
			account.deposit(100000);

			System.out.println("고객번호= " + account.getCustId());
			System.out.println("계좌번호= " + account.getAcctId());
			System.out.println("잔액= " + account.getBalance());
			// 10000원 입금
			account.deposit(10000);
			System.out.println("잔액= " + account.getBalance());
			// 20000원 출금
			account.withdraw(20000);
			System.out.println("잔액= " + account.getBalance());
			
			// Exception 테스트
			Account account2 = new Account();
			account2.setCustId("A1200");
			account2.setAcctId("222-22-3388");
			account2.deposit(5000);
			account2.withdraw(10000);

		} catch (InsufficientBalanceException e) {
			System.err.println("Error 메세지 : " + e.getMessage() + " " + e.getCurrentBalance());
		}
	}
}
