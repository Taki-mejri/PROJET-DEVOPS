package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    private Projet projet() {
        return Projet.builder().id(1L).sujet("DevOps").build();
    }

    @Test
    void addAndUpdateProjet() {
        Projet p = projet();
        when(projetRepository.save(p)).thenReturn(p);
        assertEquals("DevOps", projetService.addProjet(p).getSujet());
        assertEquals("DevOps", projetService.updateProjet(p).getSujet());
        verify(projetRepository, times(2)).save(p);
    }

    @Test
    void deleteProjet() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet()));
        when(projetRepository.findById(9L)).thenReturn(Optional.empty());
        assertNotNull(projetService.getProjetById(1L));
        assertNull(projetService.getProjetById(9L));
    }

    @Test
    void getAllProjets() {
        when(projetRepository.findAll()).thenReturn(List.of(projet()));
        assertEquals(1, projetService.getAllProjets().size());
    }
}
