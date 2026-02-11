public class Test2 {
    public static void main(String[] args) {

        Account2 a1 = new Account2(100);
        Account2 a2 = new Account2();

        a1.display();
        a2.display();

        a2.setBalance(2000);

        a1.display();
        a2.display();

        a1.deposit(500);

        a1.display();
        a2.display();

        a2.withdraw(200);

        a1.display();
        a2.display();

        Account2.setCount(20);

        Account2 a3 = new Account2();
        Account2 a4 = new Account2(700);

        a1.display();
        a2.display();
        a3.display();
        a4.display();

    }
}

