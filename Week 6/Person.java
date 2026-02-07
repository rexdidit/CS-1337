

public class Person {
    private String name;
    private String address;
    private String phoneNumber;

    public Person(){
        this.name = "";
        this.address = "";
        this.phoneNumber = "";
    }

    public Person(String name,String address, String phoneNumber){
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setAddress(String address) 
    {
        this.address = address;
    }

    public void setNumber(String phoneNumber)
     {
        this.phoneNumber = phoneNumber;
    }

    public String getName()
     {
        return name;
    }

    public String getAddress()
     {
        return address;
    }

    public String getNumber()
     {
        return phoneNumber;
    }

    public String toString() {
        return "Name: " + name + "\nAddress: " + address + "\nPhone: " + phoneNumber;
    }

    public static void main(String[] args) {
        Person[] people = new Person[4];

        //Person 
        people[0] = new Person("Bob Smith", "123 Main Street, Plano, TX 75074", "972-333-4444");
        people[1] = new Person("TEst One", "653 Idibiks St, Dallas, TX 75001", "214-123-1234");

        // Customer
        people[2] = new Customer("Test Two", "76 Enip Rd, Frisco,TX 75034", "469-111-2222", "1002-2001");
        people[3] = new Customer("Test Three", "123 Pey Ave, McKinney, TX 75070", "214-998-8889", "3004-4003");

        for (Person p : people)
        {
            System.out.println(p.toString());
            System.out.println(); 
        }
    }
}