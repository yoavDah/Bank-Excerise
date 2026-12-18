public class CalculateMethods <T> {

    public static<T extends HasMoney> int calculateSum(T[] customers,int amount)
    {
        int sum = 0;
        for (int i = 0 ; i < customers.length; i++)
        {
            if (customers[i] == null) continue;
            sum += customers[i].getAmountOfMoney();
        }
        return sum;
    }

}
