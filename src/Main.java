public class Main {




        public static void main()
        {

                Bank hapoalim = new Bank(615,BankName.HAPOALIM,new Employe[0],new Customer[3]);
                Bank leomi = new Bank(123,BankName.LEOMI,new Employe[0],new Customer[3]);
                Bank discount = new Bank(222,BankName.DISCOUNT,new Employe[0],new Customer[3],new Company[3]);


                Company[] companies = {
                        new Company("TnM",1,BankName.DISCOUNT,90000),
                        new Company("G1", 2, BankName.DISCOUNT, 1203902),
                        new Company("elbit", 3, BankName.DISCOUNT, 213321)
                };

                Customer[] customers = {
                        new Customer("Aviv","Davidov",102932,hapoalim),
                        new Customer("Arik","Einstein",999999,discount),
                        new Customer("Noa","Levinson",3229042,leomi),
                        new Customer("Alon", "Peretz", 21321321,hapoalim),
                        new Customer("Miri","Regev", 21322221,discount),
                        new Customer("David","Dizengof",1222222,leomi)
                };
                ((Runnable) ()->
                {
                        int i;
                        for (i = 0; i < customers.length; i++)
                        {
//                                S.print(customers[i].firstName);
                                customers[i].bank.addCustomer(customers[i]);
                        }
                        hapoalim.printCustomers();
                        discount.printCustomers();
                        leomi.printCustomers();
                }).run();
                ((Runnable) () ->
                {
                        int i;
                        for ( i = 0 ; i < companies.length; i++)
                        {
                                discount.addCompanyCustomer(companies[i]);
                        }
                discount.printCompanyCustomers();
                }).run();


                         }

                }