package com.kostify.backend.service;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public abstract class BaseCrudService<T, ID>
        implements CrudService<T, ID> {

    protected final JpaRepository<T, ID> repository;

    public BaseCrudService(JpaRepository<T, ID> repository) {
        this.repository = repository;
    }

    @Override
    public List<T> getAll() {
        return repository.findAll();
    }

    @Override
    public T getById(ID id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public T save(T data) {
        return repository.save(data);
    }

    @Override
    public void delete(ID id) {
        repository.deleteById(id);
    }
}