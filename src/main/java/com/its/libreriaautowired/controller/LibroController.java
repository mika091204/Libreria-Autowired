package com.its.libreriaautowired.controller;

import com.its.libreriaautowired.entity.Libro;
import com.its.libreriaautowired.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/library")
class LibroController {

    @Autowired
    private LibroService service;

    @GetMapping ("/all-books")
    public List<?> getAll() {
        return service.getAll();
    }

    @PostMapping ("/new-book")
    public String createBook(@RequestBody Libro libro){
        return service.createBook(libro);
    }

    @GetMapping ("/delete-book/{id}")
    public String deleteById(@PathVariable Integer id){
        return service.deleteById(id);
    }

    @GetMapping ("/get-book/{id}")
    public Object getById(@PathVariable Integer id){
        return service.getById(id);
    }
}
