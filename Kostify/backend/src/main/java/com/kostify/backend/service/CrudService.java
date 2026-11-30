package com.kostify.backend.service;

import java.util.List;

public interface CrudService<T, ID> {

    List<T> getAll();

    T getById(ID id);

    T save(T data);

    void delete(ID id);
}