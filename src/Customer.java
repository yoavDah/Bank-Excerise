public class Customer extends Person implements HasMoney{
    int bankAccNumber;
    Bank bank;
    int amountOfMoney = 1000;
    int creditCardNumber;


    public void getPayment(int salary)
    {
        this.amountOfMoney += salary;
    }

    public int getAmountOfMoney()
    {
        return this.amountOfMoney;
    }

    public int getBankAccNumber() {
        return bankAccNumber;
    }

    public void setBankAccNumber(int bankAccNumber) {
        this.bankAccNumber = bankAccNumber;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }

    public Customer(String firstName, String lastName, int id, Bank bank) {
        super(firstName, lastName, id);
        this.bank = bank;
    }
}
