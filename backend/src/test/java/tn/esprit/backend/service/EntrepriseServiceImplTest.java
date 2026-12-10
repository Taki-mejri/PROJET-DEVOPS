package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise() {
        return Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build();
    }

    @Test
    void addEntreprise() {
        Entreprise e = entreprise();
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertEquals("Esprit", entrepriseService.addEntreprise(e).getNom());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void updateEntreprise() {
        Entreprise e = entreprise();
        e.setAdresse("Ariana");
        when(entrepriseRepository.save(e)).thenReturn(e);
        assertEquals("Ariana", entrepriseService.updateEntreprise(e).getAdresse());
    }

    @Test
    void deleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise()));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.empty());
        assertNotNull(entrepriseService.getEntrepriseById(1L));
        assertNull(entrepriseService.getEntrepriseById(2L));
    }

    @Test
    void getAllEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise(), entreprise()));
        assertEquals(2, entrepriseService.getAllEntreprises().size());
    }
}
