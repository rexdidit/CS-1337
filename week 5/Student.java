public class Student {
    private String name = null; 
    private int age = 0;        
    
    public Student(String name, int age){
        setName(name);
        setAge(age);
    }

    public void setName(String name)
     {
        this.name = name;
    }

    public void setAge(int age)
     {
        this.age = (age > 0) ? age : 0;
    }

    public String getName() 
    {
        return name;
    }

    public int getAge()
     {
        return age;
    }

    public String getSchoolingLevel()
     {
        if (age == 5) return "Kindergarten";
        if (age >= 6 && age <= 10) return "Elementary School";
        if (age >= 11 && age <= 13) return "Intermediate School";
        if (age >= 14 && age <= 17) return "High School";
        if (age >= 18) return "College";
        return "Too young for school";
    }
}
