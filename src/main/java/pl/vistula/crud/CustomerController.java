package pl.vistula.crud;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) { this.repo = repo; }

    // GET /api/customers  and  GET /api/customers?name=John
    @GetMapping
    public List<Customer> all(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) return repo.findAll();
        return repo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    // GET /api/customers/{id}  -> 200 or 404
    @GetMapping("/{id}")
    public ResponseEntity<Customer> one(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // POST /api/customers  -> 201 (400 if validation fails)
    @PostMapping
    public ResponseEntity<Customer> create(@Valid @RequestBody Customer c) {
        c.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(c));
    }

    // PUT /api/customers/{id}  -> 200 or 404
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @Valid @RequestBody Customer c) {
        return repo.findById(id).map(existing -> {
            existing.setFirstName(c.getFirstName());
            existing.setLastName(c.getLastName());
            existing.setEmail(c.getEmail());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/customers/{id}  -> 204 or 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
