package pl.vistula.crud;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class InfoController {

    @Value("${app.student-id}") private String studentId;
    @Value("${app.name}") private String applicationName;
    @Value("${app.version}") private String version;

    // GET /api/info  (no authentication)
    @GetMapping("/api/info")
    public Map<String, String> info() {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("studentId", studentId);
        m.put("applicationName", applicationName);
        m.put("version", version);
        return m;
    }
}
