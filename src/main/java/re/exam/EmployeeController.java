package re.exam;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/api/v1/employees")
    public List<Employee> getAllEmployees() {
        return Arrays.asList(
                new Employee(1L, "Nguyen Van A", 15000000),
                new Employee(2L, "Tran Thi B", 20000000),
                new Employee(3L, "Le Van C", 18000000)
        );
    }
}
