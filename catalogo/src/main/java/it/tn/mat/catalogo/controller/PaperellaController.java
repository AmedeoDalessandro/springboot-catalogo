package it.tn.mat.catalogo.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;

import it.tn.mat.catalogo.domain.Categoria;
import it.tn.mat.catalogo.domain.Paperella;
import it.tn.mat.catalogo.domain.PaperellaForm;
import it.tn.mat.catalogo.services.PaperellaService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
public class PaperellaController {
    @Autowired
    private PaperellaService paperellaService;
    
    @ModelAttribute("categorie")
    public Categoria[] categorie() {
        return Categoria.values();
    }

    @GetMapping
    public ModelAndView Lista(@RequestParam(value = "search", required = false, defaultValue = "") String search) {
        var paperelle = search.isEmpty() 
            ? paperellaService.getAllPaperelle()
            : paperellaService.searchByNome(search);
        return new ModelAndView("ListaPaperelle")
            .addObject("paperelle", paperelle)
            .addObject("search", search);
    }

    @GetMapping("paperella/{id}")
    public ModelAndView detailvistaPaperella(@PathVariable("id") UUID id) {
        Paperella paperella = paperellaService.getPaperellaById(id);
        if (paperella == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Paperella non trovata");
        }
        return new ModelAndView("paperella-detail").addObject("paperella", paperella);
    }

    @GetMapping("/new")
    public ModelAndView newPaperellaForm() {
        return new ModelAndView("newPaperellaForm").addObject("paperellaform", new PaperellaForm());
    }   

    @PostMapping("/new")
    public ModelAndView newPaperella(@ModelAttribute @Valid PaperellaForm paperellaForm, BindingResult br, RedirectAttributes attr) {
        if (br.hasErrors()) {
            return new ModelAndView("newPaperellaForm").addObject("paperellaform", paperellaForm);
        }
        Paperella p = paperellaService.createPaperella(paperellaForm);
        attr.addFlashAttribute("newPaperella", "Paperella aggiunta con successo!");
        return new ModelAndView("redirect:/paperella/" + p.getId());
    }

    @GetMapping("paperella/edit/{id}")
    public ModelAndView editPaperellaForm(@PathVariable("id") UUID id) {
        Paperella paperella = paperellaService.getPaperellaById(id);

        PaperellaForm paperellaForm = new PaperellaForm();
        paperellaForm.setNome(paperella.getNome());
        paperellaForm.setProduttore(paperella.getProduttore());
        paperellaForm.setAnno(paperella.getAnno());
        try {
            paperellaForm.setCategoria(Categoria.valueOf(paperella.getCategoria()));
        } catch (IllegalArgumentException e) {
            paperellaForm.setCategoria(null);
        }

        return new ModelAndView("paperella-edit")
                .addObject("paperellaForm", paperellaForm)
                .addObject("paperellaId", id);
    }

    @PostMapping("paperella/edit/{id}")
    public ModelAndView editPaperella(@PathVariable("id") UUID id, @ModelAttribute @Valid PaperellaForm paperellaForm,
            BindingResult br, RedirectAttributes attr) {
        if (br.hasErrors()) {
            return new ModelAndView("paperella-edit")
                    .addObject("paperellaForm", paperellaForm)
                    .addObject("paperellaId", id);
        }

        try {
            paperellaService.updatePaperella(id, paperellaForm);
            attr.addFlashAttribute("updatePaperella", "Paperella aggiornato con successo!");
            return new ModelAndView("redirect:/paperella/" + id);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @GetMapping("paperella/delete/{id}")
    public ModelAndView deletePaperella(@PathVariable("id") UUID id, RedirectAttributes attr) {
        try {
            paperellaService.deletePaperella(id);
            attr.addFlashAttribute("deletePaperella", "Paperella eliminato con successo!");
            return new ModelAndView("redirect:/");
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @GetMapping("paperella/deleteAll")
    public ModelAndView deleteAllPaperella(RedirectAttributes attr) {
        paperellaService.deletePaperellaAll();
        attr.addFlashAttribute("deleteAll", "Tutti i paperella sono stati eliminati con successo!");
        return new ModelAndView("redirect:/");
    }
}
