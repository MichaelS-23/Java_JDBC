package com.mike.java.jdbc.repository;

import java.util.List;

public interface Repository<T> {
    List<T> getAll();
    T getById(Long id);
    void save(T product);
    void delete(Long id);
}
