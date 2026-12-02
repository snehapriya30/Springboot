package CollegeStudentManagement.Controller;

import java.util.ArrayList;

import com.college.student.model.Student;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    static ArrayList<Student> students = new ArrayList<>();
    static {
        students.add(new Student(
            101, "Rahul", 21, "Male",
            "CSE", "rahul@gmail.com", 85.5
        ));

        students.add(new Student(
            102, "Priya", 20, "Female",
            "ECE", "priya@gmail.com", 92.0
        ));

        students.add(new Student(
            103, "Arjun", 22, "Male",
            "CSE", "arjun@gmail.com", 78.5
        ));
    }

    @GetMapping
    public ArrayList<Student> getAllStudents() {

        return students;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {
                return ResponseEntity.ok(s);
            }
        }

        return ResponseEntity.status(404)
                .body("Student not found");
    }

    @GetMapping("/department")
    public ArrayList<Student> getByDepartment(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    @GetMapping("/search")
    public ArrayList<Student> searchByName(
            @RequestParam String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getStudentName().toLowerCase()
                    .contains(name.toLowerCase())) {

                result.add(s);
            }
        }

        return result;
    }
    @GetMapping("/filter")
    public ArrayList<Student> filterByMarks(
            @RequestParam double minMarks) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getMarks() > minMarks) {
                result.add(s);
            }
        }

        return result;
    }
    @PostMapping
    public ResponseEntity<String> addStudent(
            @RequestBody Student student) {

        for (Student s : students) {

            if (s.getStudentId() == student.getStudentId()) {
                return ResponseEntity.status(409)
                        .body("Student ID already exists");
            }
        }

        students.add(student);

        return ResponseEntity.ok("Student added successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());

                return ResponseEntity.ok(
                        "Student updated successfully"
                );
            }
        }

        return ResponseEntity.status(404)
                .body("Student not found");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable int id) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                students.remove(s);

                return ResponseEntity.ok(
                        "Student deleted successfully"
                );
            }
        }

        return ResponseEntity.status(404)
                .body("Student not found");
    }
}
