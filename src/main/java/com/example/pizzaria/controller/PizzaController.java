package com.example.pizzaria.controller;

import com.example.pizzaria.model.Pizza;
import com.example.pizzaria.repository.PizzaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pizzas")
public class PizzaController {

    private final PizzaRepository repo;

    public PizzaController(PizzaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Pizza> list() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pizza> get(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pizza> create(@Valid @RequestBody Pizza pizza) {
        Pizza saved = repo.save(pizza);
        return ResponseEntity.created(URI.create("/api/pizzas/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pizza> update(@PathVariable Long id, @Valid @RequestBody Pizza pizza) {
        return repo.findById(id).map(existing -> {
            existing.setNome(pizza.getNome());
            existing.setDescricao(pizza.getDescricao());
            existing.setPreco(pizza.getPreco());
            repo.save(existing);
            return ResponseEntity.ok(existing);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repo.findById(id).map(existing -> {
            repo.delete(existing);
            return ResponseEntity.noContent().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
