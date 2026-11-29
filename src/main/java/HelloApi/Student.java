package HelloApi;

// Ye ek simple class hai jo ek student ko represent karti hai.
// Bas 2 cheezein: naam aur age.
public class Student {

    private String name;
    private int age;

    // Empty constructor (Spring ko JSON se object banane ke liye chahiye)
    public Student()
    {
    }

    // Constructor: object banate waqt hi naam aur age set kar do
    public Student(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    // Getters aur setters: data padhne aur badalne ke liye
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
