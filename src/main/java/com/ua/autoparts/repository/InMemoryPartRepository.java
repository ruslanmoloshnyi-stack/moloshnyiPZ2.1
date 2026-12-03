package com.ua.autoparts.repository;
import com.ua.autoparts.domain.Part;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
@org.springframework.context.annotation.Profile("inmemory")
public class InMemoryPartRepository implements PartRepository {
    private final Map<Long, Part> parts = new LinkedHashMap<>();
    private long nextId = 1;
    public List<Part> findAll() { return new ArrayList<>(parts.values()); }
    public Optional<Part> findById(Long id) { return Optional.ofNullable(parts.get(id)); }
    public Part save(Part part) {
        Long id = part.id() == null ? nextId++ : part.id();
        Part saved = new Part(id, part.name(), part.brand(), part.category(),
                part.partNumber(), part.price(), part.stock(), part.description());
        parts.put(id, saved);
        return saved;
    }
    public void deleteById(Long id) { parts.remove(id); }
    public void deleteAll() { parts.clear(); }
}
