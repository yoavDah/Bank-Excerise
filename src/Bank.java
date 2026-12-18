import java.util.Arrays;

public class Bank {
    private int id;
    BankName name;
    Employe[] employes;
    Customer[] customers;
    private Company[] companies;
    int revenues;
    int expenses;

    BankName[] banksWithCompanyCustomers = {BankName.DISCOUNT};


    public void setCompanies(Company[] companies) {
        if (this.name != BankName.DISCOUNT) return;
        this.companies = companies;
    }

    public void printCustomers()
    {
        int i;
        S.print(this.name + " [ ");
        for (i = 0; i < customers.length; i++)
        {
            if (customers[i] == null) continue;
            S.print(customers[i].firstName + " , ");
        }
        S.println(" ] ");
    }

    public void printCompanyCustomers()
    {
        if (this.name != BankName.DISCOUNT) return;
        int i;
        S.print(this.name + "[");
        for (i = 0; i < companies.length; i++)
        {
            if (companies[i] == null) continue;
            S.print(companies[i].name + " , ");
        }
        S.println(" ] ");
    }


    public void addCompanyCustomer(Company company)
    {
        if (!Arrays.asList(banksWithCompanyCustomers).contains(this.name)) return;
        int i;
        for (i = 0; i < companies.length; i++)
        {
            if (companies[i] == null)
            {
                companies[i] = company;
                break;

            }
        }
    }

    public void addCustomer(Customer customer)
    {
        int i;
        for (i = 0; i < customers.length; i++) {
            if (customers[i] == null) {

                customers[i] = customer;
                return;

            }
        }
                Customer[] biggerArray = new Customer[i + 1];
                for (i = 0 ; i < customers.length; i++)
                {
                    biggerArray[i] = customers[i];
                }
                biggerArray[biggerArray.length - 1] = customer;
                this.setCustomers(biggerArray);

        }


    public Customer[] getCustomers() {
        return customers;
    }

    public void setCustomers(Customer[] customers) {
        this.customers = customers;
    }

    public Company[] getCompanies()
    {
        return this.companies;
    }

    public void calculateCustomerMoney()
    {
        switch (this.name) {
            case BankName.HAPOALIM:
                revenues += CalculateMethods.calculateSum(customers, revenues);
            S.print(revenues);
                break;
            case BankName.LEOMI:
                revenues -= CalculateMethods.calculateSum(customers, revenues);
                revenues -= CalculateMethods.calculateSum(companies, revenues);
                S.print(revenues);
                break;
            case BankName.DISCOUNT :
                revenues = CalculateMethods.calculateSum(customers, revenues);
                S.print(revenues);
                break;
        }
    }


    public void increaseExpenses(int expensesToAdd)
    {
        this.expenses += expensesToAdd;
    }

    public void increaseRevenue(int revenueToAdd)
    {
        this.revenues += revenueToAdd;
    }


    public void takePayment(Customer customer, int payment)
    {
        if (customer.getBank() != this)
        {
            S.print("this person is not in this bank!");
            return;
        }

        if (customer.getAmountOfMoney() <= 0)
        {
            S.print("you dont have money to spend");
            return;
        }

        if (customer.getAmountOfMoney() < payment)
        {
            S.print("you dont have this amount of money! you have " + customer.getAmountOfMoney()
            + " while you requested for " + payment);
            return;
        }

        increaseRevenue(payment);
        customer.amountOfMoney -= payment;
        S.print("Payment was done successfully!");

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BankName getName() {
        return name;
    }



    public Employe[] getEmployes() {
        return employes;
    }

    public void setEmployes(Employe[] employes) {
        this.employes = employes;
    }

    public int getRevenues() {
        return revenues;
    }

    public void setRevenues(int revenues) {
        this.revenues = revenues;
    }

    public int getExpenses() {
        return expenses;
    }

    public void setExpenses(int expenses) {
        this.expenses = expenses;
    }

    public Bank(int id, BankName name, Employe[] employes, Customer[] customers, Company[] companies) {
        try {
            if (!Arrays.asList(banksWithCompanyCustomers).contains(name))
            {
                throw new IllegalArgumentException("You cannot add Company[] array");
            }
        } catch (IllegalArgumentException e)
        {
            S.println(e.getMessage());
            return;
        }


        this.id = id;
        this.name = name;
        this.employes = employes;
        this.customers = customers;
        this.companies = companies;
    }

    public Bank(int id, BankName name, Employe[] employes, Customer[] customers) {
        try{
            if (Arrays.asList(banksWithCompanyCustomers).contains(name))
            {
                throw new IllegalArgumentException("You must add Companies array");
            }
        }
        catch (IllegalArgumentException e)
        {
            S.println(e.getMessage());
            return;
        }

        this.id = id;
        this.name = name;
        this.employes = employes;
        this.customers = customers;
    }


}
