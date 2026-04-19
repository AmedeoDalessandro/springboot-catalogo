package it.tn.mat.catalogo.services;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.tn.mat.catalogo.domain.Paperella;
import it.tn.mat.catalogo.domain.PaperellaForm;
import it.tn.mat.catalogo.repositories.PaperellaRepository;

@Service
public class PaperellaService {
    @Autowired
    private PaperellaRepository paperellaRepository;

    public List<Paperella> getAllPaperelle() {
        return paperellaRepository.findAll();
    }

    public List<Paperella> searchByNome(String searchTerm) {
        return paperellaRepository.findAll().stream()
            .filter(p -> p.getNome().toLowerCase().contains(searchTerm.toLowerCase()))
            .toList();
    }

    public Paperella getPaperellaById(UUID id) {
        return paperellaRepository.findById(id).orElse(null);
    }

    public Paperella createPaperella(PaperellaForm paperellaform) {
        Paperella paperella = new Paperella();
        paperella.setNome(paperellaform.getNome());
        paperella.setProduttore(paperellaform.getProduttore());
        paperella.setCategoria(paperellaform.getCategoria().toString());
        paperella.setAnno(paperellaform.getAnno());
        return paperellaRepository.save(paperella);
    }

    public Paperella updatePaperella(UUID id, PaperellaForm paperellaform) {
        Paperella paperella = paperellaRepository.findById(id).orElse(null);
        if (paperella != null) {
            paperella.setNome(paperellaform.getNome());
            paperella.setProduttore(paperellaform.getProduttore());
            paperella.setCategoria(paperellaform.getCategoria().toString());
            paperella.setAnno(paperellaform.getAnno());
            return paperellaRepository.save(paperella);
        }
        return null;
    }

    public void deletePaperella(UUID id) {
        paperellaRepository.deleteById(id);
    }

    public void deletePaperellaAll() {
        paperellaRepository.deleteAll();
    }
}
