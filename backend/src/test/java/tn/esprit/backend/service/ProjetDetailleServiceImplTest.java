package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    private ProjetDetaille pd() {
        return ProjetDetaille.builder().id(1L).description("API REST").technologie("Spring Boot")
                .coutProvisoire(1500.0).dateDebut(LocalDate.of(2026, 12, 1)).build();
    }

    @Test
    void crudProjetDetaille() {
        ProjetDetaille d = pd();
        when(projetDetailleRepository.save(d)).thenReturn(d);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));
        when(projetDetailleRepository.findAll()).thenReturn(List.of(d));

        assertEquals("Spring Boot", projetDetailleService.addProjetDetaille(d).getTechnologie());
        assertEquals(1500.0, projetDetailleService.updateProjetDetaille(d).getCoutProvisoire());
        assertSame(d, projetDetailleService.getProjetDetailleById(1L));
        assertEquals(1, projetDetailleService.getAllProjetsDetailles().size());
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(projetDetailleRepository.findByProjetId(2L)).thenReturn(List.of(pd()));
        assertEquals(1, projetDetailleService.getProjetDetaillesByProjet(2L).size());
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille d = pd();
        Projet p = Projet.builder().id(2L).sujet("DevOps").build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(p));
        when(projetDetailleRepository.save(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));

        assertSame(p, projetDetailleService.assignProjetDetailleToProjet(1L, 2L).getProjet());
    }
}
