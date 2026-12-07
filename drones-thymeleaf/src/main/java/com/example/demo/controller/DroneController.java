package com.example.demo.controller;

import com.example.demo.model.Drones;
import com.example.demo.service.DroneService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController//в жсон
@RequestMapping("/api/drones")
public class DroneController {
    private final DroneService service;

    public DroneController(DroneService service) {
        this.service = service;
    }

    @GetMapping
    public List<Drones> show() {
        return service.show();
    } //json сп
//http url
    @GetMapping("/{id}")
    public ResponseEntity<Drones> find(@PathVariable("id") int id) {
        Drones d = service.find(id);
        if (d == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(d);
    }


    @PostMapping//н соз
    public void add(@RequestBody Drones d) {
        service.add(d);
    }

    @PutMapping("/{id}")//обн
    public ResponseEntity<Drones> update(@PathVariable("id") int id, @RequestBody Drones d) {
        Drones updated = service.update(id, d);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") int id) {
        if (!service.delete(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Deleted");
    }
}