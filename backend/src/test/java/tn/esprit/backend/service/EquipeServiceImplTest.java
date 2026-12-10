package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;
    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    private Equipe equipe() {
        return Equipe.builder().id(1L).nom("Alpha").specialite("Backend").projets(new ArrayList<>()).build();
    }

    @Test
    void crudEquipe() {
        Equipe e = equipe();
        when(equipeRepository.save(e)).thenReturn(e);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(equipeRepository.findAll()).thenReturn(List.of(e));

        assertEquals("Alpha", equipeService.addEquipe(e).getNom());
        assertEquals("Alpha", equipeService.updateEquipe(e).getNom());
        assertSame(e, equipeService.getEquipeById(1L));
        assertEquals(1, equipeService.getAllEquipes().size());
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipesByEntreprise() {
        when(equipeRepository.findByEntrepriseId(3L)).thenReturn(List.of(equipe()));
        assertEquals(1, equipeService.getEquipesByEntreprise(3L).size());
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe e = equipe();
        Entreprise ent = Entreprise.builder().id(3L).nom("Esprit").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(3L)).thenReturn(Optional.of(ent));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        assertSame(ent, equipeService.assignEquipeToEntreprise(1L, 3L).getEntreprise());
    }

    @Test
    void assignEquipeToProjet() {
        Equipe e = equipe();
        Projet p = Projet.builder().id(5L).sujet("DevOps").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        assertTrue(equipeService.assignEquipeToProjet(1L, 5L).getProjets().contains(p));
    }
}
