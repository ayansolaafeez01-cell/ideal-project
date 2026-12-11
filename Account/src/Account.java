public class                                                                                                                                                                                                                                                          Account {
    public boolean checkaccount() {

        return false;
    }

    private int balance = 0;

    public void deposit(int amount) {

        balance = balance + amount;
    }

    public int getBalance() {

        return balance;
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        }
    }

    public boolean wrongPassword() {
        return true;
    }

    private int moneySendPerDay;
    public void HighestAmount(int amount) {
        moneySendPerDay = amount;

    }

    public int moneysendperday() {
        return moneySendPerDay;

    }
    private int OneMillion;
    public void Receive(int Receive) {
        OneMillion = Receive;

    }

    public int OneMillion() {
        return OneMillion;
    }
}


