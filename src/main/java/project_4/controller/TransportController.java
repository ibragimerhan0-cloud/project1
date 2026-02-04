package project_4.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project_4.dao.TransportDao;
import project_4.dto.TransportRequest;
import project_4.model.Bus;
import project_4.model.Tram;
import project_4.model.Transport;

import java.util.List;

@RestController
@RequestMapping("/api/transports")
public class TransportController {

    private final TransportDao dao;

    public TransportController(TransportDao dao) {
        this.dao = dao;
        this.dao.createTable(); // создаём таблицу при старте
    }

    @GetMapping
    public List<Transport> getAll() {
        return dao.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transport> getById(@PathVariable int id) {
        Transport t = dao.findById(id);
        if (t == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(t);
    }

    @PostMapping
    public Transport create(@RequestBody TransportRequest req) {
        Transport t = fromReq(req);
        int id = dao.insert(t);
        t.setId(id);
        return t;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable int id, @RequestBody TransportRequest req) {
        Transport t = fromReq(req);
        boolean ok = dao.update(id, t);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean ok = dao.delete(id);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.ok().build();
    }

    private Transport fromReq(TransportRequest req) {
        if (req != null && "Tram".equalsIgnoreCase(req.type)) {
            return new Tram(req.routeNumber, req.capacity, req.color);
        }
        return new Bus(req.routeNumber, req.capacity, req.color);
    }
}
