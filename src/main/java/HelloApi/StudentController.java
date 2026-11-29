package HelloApi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Ye class web requests handle karti hai aur JSON return karti hai.
@RestController
// Is class ke saare URLs /students se shuru honge.
@RequestMapping("/students")
public class StudentController
{

    // Ye hamara "database" hai. Ek simple Java list.
    // Dhyan rakho: app band karoge to data gayab ho jayega,
    // kyunki ye sirf memory mein hai.
    private List<Student> students = new ArrayList<>();

    // Jab app start hoti hai, ye constructor chalta hai.
    // Hum 2 students pehle se daal dete hain taaki kuch dikhe.
    public StudentController()
    {
        students.add(new Student("Rahul", 20));
        students.add(new Student("Priya", 22));
    }

    // GET /students -> saare students dikhao
    @GetMapping
    public List<Student> getAll()
    {
        return students;
    }

    // POST /students -> naya student add karo
    // @RequestBody: jo JSON tum bhejoge, wo Student object ban jayega.
    @PostMapping
    public Student add(@RequestBody Student student)
    {
        students.add(student);
        return student;
    }
}
