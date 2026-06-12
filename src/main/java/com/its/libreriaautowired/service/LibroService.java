package com.its.libreriaautowired.service;

import com.its.libreriaautowired.entity.Libro;
import org.springframework.stereotype.Service;

import java.util.List;

public interface LibroService {
    List<?> getAll();
    String createBook(Libro libro);
    Object getById(Integer id);
    String deleteById(Integer id);
}
