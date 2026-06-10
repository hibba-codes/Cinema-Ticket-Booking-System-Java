class Person
{
    String name;
    int customerId;
    double bill;

    public Person(String n, int c)
    {
        this.name = n;
        this.customerId = c;
    }
    public void show_customer_Information()
    {
        System.out.println("Customer Name : " + name);
        System.out.println("Customer ID : " + customerId);
    }
}
