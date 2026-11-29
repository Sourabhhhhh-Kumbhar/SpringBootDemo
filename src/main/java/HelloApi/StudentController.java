package HelloApi;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController
{
    private List<Student> students = new ArrayList<>();

    public StudentController()
    {
        students.add(new Student("Rahul", 20));
        students.add(new Student("Karan", 22));
    }

    @GetMapping
    public List<Student>getAll()
    {
        return students;
    }

    @PostMapping
    public Student add(@RequestBody Student student)
    {
        students.add(student);
        return student;
    }
}
