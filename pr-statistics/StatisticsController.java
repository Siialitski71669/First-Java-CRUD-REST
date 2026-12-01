package pl.vistula.crud;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/customers/statistics")
public class StatisticsController {

    private final CustomerRepository repo;

    @Value("${app.contributor-student-id}")
    private String contributorStudentId;

    public StatisticsController(CustomerRepository repo) { this.repo = repo; }

    // GET /api/customers/statistics  (calculated from the database, not hardcoded)
    @GetMapping
    public Map<String, Object> stats() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("totalCustomers", repo.count());
        m.put("contributorStudentId", contributorStudentId);
        return m;
    }
}
