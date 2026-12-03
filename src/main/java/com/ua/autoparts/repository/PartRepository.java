package com.ua.autoparts.repository;
import com.ua.autoparts.domain.Part;
import java.util.*;
public interface PartRepository {
    List<Part> findAll();
    Optional<Part> findById(Long id);
    Part save(Part part);
    void deleteById(Long id);
    void deleteAll();
}
