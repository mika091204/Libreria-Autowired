package com.its.libreriaautowired.entity;

import com.its.libreriaautowired.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public class Libro {
    private Integer id;
    private String titolo;
    private String autore;
    private String codice;

    public Libro() {}

    public Libro(Integer id, String titolo, String autore, String codice) {
        this.id = id;
        this.titolo = titolo;
        this.autore = autore;
        this.codice = codice;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titolo='" + titolo + '\'' +
                ", autore='" + autore + '\'' +
                ", codice='" + codice + '\'' +
                '}';
    }
}
