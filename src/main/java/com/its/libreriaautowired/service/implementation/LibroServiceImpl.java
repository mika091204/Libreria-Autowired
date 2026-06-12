package com.its.libreriaautowired.service.implementation;

import com.its.libreriaautowired.entity.Libro;
import com.its.libreriaautowired.service.LibroService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class LibroServiceImpl implements LibroService {

    private static List<Libro> libri = new ArrayList<>();


    @Override
    public List<?> getAll() {
        List<String> msg = new ArrayList<>();
        msg.add("La lista dei libri è vuota.");

        if (libri.isEmpty()) {
            return msg;
        } else {
            return libri;
        }
    }

    @Override
    public String createBook(Libro libro) {

        if (libro != null) {
            Integer id = libro.getId();
            Boolean validId = checkId(id);

            if (!validId) {
                return "Errore! ID invalido o esistente.";
            }

            String codice = libro.getCodice();
            Boolean validCodice = checkCodice(codice);

            if (!validCodice) {
                return "Errore! Codice invalido o esistente.";
            }

            if (libro.getAutore() != null && libro.getTitolo() != null) {
                String titolo = libro.getTitolo();
                String autore = libro.getAutore();
                Boolean existingBook = checkBook(titolo, autore);

                if (!existingBook) {
                    libri.add(libro);
                    return "Libro aggiunto con successo!";
                }
            }

        }

        return "Errore! Controlla i dati inseriti e riprova.";
    }

    @Override
    public Object getById(Integer id) {
        if (id!=null && id>0) {
            for (Libro l : libri) {
                if (id.equals(l.getId())) {
                    return l;
                }
            }
            return "Errore! Libro non trovato.";
        }

        return "Errore! Id non valido.";
    }


    @Override
    public String deleteById(Integer id) {
        Object libro = getById(id);
        if (libro instanceof Libro){
            libri.remove(libro);
            return "Libro rimosso con successo.";
        }

        return "Libro non trovato.";
    }

    private Boolean checkId(Integer id){
        if (id==null || id<=0) {
            return false;
        }

        for (Libro l : libri){
            if (id.equals(l.getId())) {
                return false;
            }
        }

        return true;
    }

    private Boolean checkCodice(String codice){

        if (codice==null || !codice.toUpperCase().matches("[A-Z]\\d{3}")) {
            return false;
        }

        for (Libro l : libri){
            if (codice.equalsIgnoreCase(l.getCodice())) {
                return false;
            }
        }

        return true;
    }

    private Boolean checkBook(String titolo, String autore){

        for (Libro l : libri){
            if (titolo.equalsIgnoreCase(l.getTitolo()) && autore.equalsIgnoreCase(l.getAutore())){
                return true;
            }
        }

        return false;
    }
}
