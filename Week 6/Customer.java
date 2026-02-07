public class Customer extends Person {
    private String customerNumber;

    public Customer()
    {
        super();
        this.customerNumber = "";
    }

    public Customer(String name, String address, String phoneNumber, String customerNumber)
     {
        super(name, address, phoneNumber);
        this.customerNumber = customerNumber;
    }

    public void setCustomerNumber(String customerNumber)
     {
        this.customerNumber = customerNumber;
    }

    public String getCustomerNumber()
     {
        return customerNumber;
    }

    @Override
    public String toString()
     {
        return super.toString() + "\nCustomer Number: " + customerNumber;
    }
}
