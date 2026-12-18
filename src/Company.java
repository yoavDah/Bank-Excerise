public class Company implements HasMoney
{
    String name;
    int id;
    BankName bank;
    int amountOfMoney;

    public Company(String name, int id, BankName bank, int amountOfMoney)
    {
        this.name = name;
        this.id = id;
        this.bank = bank;
        this.amountOfMoney = amountOfMoney;
    }

    @Override
    public int getAmountOfMoney() {
        return amountOfMoney;
    }
}
