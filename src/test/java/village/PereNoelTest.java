package village;

import batiments.types.Atelier;
import batiments.types.Boutique;
import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.humanoides.Lutin;
import personnages.creatures.Renne;
import personnages.Sexe;

import static org.junit.jupiter.api.Assertions.*;

class PereNoelTest {

    @Test
    void pereNoelEstUnSingleton() {
        // Deux appels à getInstance() doivent renvoyer exactement le même objet en mémoire
        PereNoel p1 = PereNoel.getInstance();
        PereNoel p2 = PereNoel.getInstance();

        assertNotNull(p1);
        assertSame(p1, p2);
    }

    @Test
    void demanderEntretienFonctionneSeulementSiSaleEtVide() {
        PereNoel pereNoel = PereNoel.getInstance();
        Atelier atelier = new Atelier();
        atelier.ouvrir();

        // Au départ, l'atelier est propre -> entretien impossible
        assertFalse(pereNoel.demanderEntretien(atelier));

        // On le salit 2 fois (BON -> CORRECT -> MAUVAIS)
        atelier.salir();
        atelier.salir();

        // Il est maintenant sale et vide -> entretien réussi
        assertTrue(pereNoel.demanderEntretien(atelier));
    }

    @Test
    void transfererPersonnageDeplaceLePersonnage() {
        PereNoel pereNoel = PereNoel.getInstance();
        Atelier atelier = new Atelier();
        Boutique boutique = new Boutique();
        atelier.ouvrir();
        boutique.ouvrir();

        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 10, false);
        atelier.accueillir(lutin);

        // On transfère le lutin de l'atelier vers la boutique
        boolean reussi = pereNoel.transfererPersonnage(lutin, atelier, boutique);

        // Assert : le transfert a réussi, il n'est plus dans l'atelier mais dans la boutique
        assertTrue(reussi);
        assertFalse(atelier.getPersonnages().contains(lutin));
        assertTrue(boutique.getPersonnages().contains(lutin));
    }

    @Test
    void transfertRefuseLaisseLePersonnageDansSonBatiment() {
        PereNoel pereNoel = PereNoel.getInstance();
        Enclos enclos = new Enclos();
        Atelier atelier = new Atelier();
        enclos.ouvrir();
        atelier.ouvrir();

        Renne renne = new Renne("Rudolph", Sexe.HOMME, 12, 0, 0, 15, false);
        enclos.accueillir(renne);

        // Même bâtiment -> refusé
        assertFalse(pereNoel.transfererPersonnage(renne, enclos, enclos));
        // Un renne ne peut pas entrer dans un atelier -> refusé et il reste dans l'enclos
        assertFalse(pereNoel.transfererPersonnage(renne, enclos, atelier));
        assertTrue(enclos.getPersonnages().contains(renne));
        assertFalse(atelier.getPersonnages().contains(renne));
    }

    @Test
    void examinerOuEntretenirNullLanceUneException() {
        PereNoel pereNoel = PereNoel.getInstance();

        assertThrows(IllegalArgumentException.class, () -> pereNoel.examinerBatiment(null));
        assertThrows(IllegalArgumentException.class, () -> pereNoel.demanderEntretien(null));
    }
}