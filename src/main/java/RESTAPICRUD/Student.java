package RESTAPICRUD;

public class Student
{
    private int id;        // Unique identifier for the student
    private String name;   // Student's name
    private int age;       // Student's age

    public Student() {}    // No-arg constructor needed so Jackson can convert JSON to object

    public Student(int id, String name, int age) { // Convenience constructor
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Getters and setters are required for JSON serialization/deserialization
    public int getId()
    {
        return id;
    }
    public void setId(int id)
    {
        this.id = id;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public int getAge()
    {
        return age;
    }
    public void setAge(int age)
    {
        this.age = age;
    }
}