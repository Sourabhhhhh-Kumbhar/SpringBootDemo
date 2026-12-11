package RESTAPICRUD;



import RESTAPICRUD.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController // Combines @Controller and @ResponseBody, so return values are sent as JSON
@RequestMapping("/api/students") // Base URL for every endpoint in this class
public class StudentController
{

    private final List<Student> students = new ArrayList<>(); // Fake in-memory "database"

    @GetMapping // Handles GET /api/students
    public List<Student> getAll() {
        return students; // Returns all students as a JSON array
    }

    @GetMapping("/{id}") // Handles GET /api/students/1
    public ResponseEntity<Student> getById(@PathVariable int id) { // @PathVariable pulls {id} from the URL
        return students.stream()
                .filter(s -> s.getId() == id) // Find the student with matching id
                .findFirst()
                .map(ResponseEntity::ok) // Return 200 OK with the student if found
                .orElse(ResponseEntity.notFound().build()); // Return 404 if not found
    }

    @PostMapping // Handles POST /api/students
    public Student create(@RequestBody Student student) { // @RequestBody converts incoming JSON to a Student object
        students.add(student); // Save the new student to the list
        return student; // Return the created student
    }

    @PutMapping("/{id}") // Handles PUT /api/students/1
    public ResponseEntity<Student> update(@PathVariable int id, @RequestBody Student updated) {
        for (Student s : students)
        {
            if (s.getId() == id)
            { // Find the student to update
                s.setName(updated.getName()); // Update the name
                s.setAge(updated.getAge());   // Update the age
                return ResponseEntity.ok(s);  // Return 200 OK with updated student
            }
        }
        return ResponseEntity.notFound().build(); // Return 404 if no match
    }

    @DeleteMapping("/{id}") // Handles DELETE /api/students/1
    public ResponseEntity<Void> delete(@PathVariable int id)
    {
        boolean removed = students.removeIf(s -> s.getId() == id); // Remove student and check if anything was deleted
        return removed ? ResponseEntity.noContent().build() // 204 No Content on success
                : ResponseEntity.notFound().build(); // 404 if nothing was removed
    }
}