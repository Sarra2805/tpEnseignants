package champollion;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;
	Salle salle;
		
	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");
		salle = new Salle("B101", 30);		
	}
	
	private Intervention inter(UE ue, TypeIntervention type, int duree) {
        return new Intervention(ue, type, salle, new Date(), 8, duree);
    }

	@Test
    public void testNouvelEnseignantSansService() {
        assertEquals(0, untel.heuresPrevues());}
	
	@Test
	public void testAjouteHeures() {
                // 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml));

		// 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);
                
		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml));		
		
	}
	@Test
    public void testHeuresEquivalentTD(){
        untel.ajouteEnseignement(uml, 10, 10, 10);
        assertEquals(33, untel.heuresPrevues());
        assertEquals(33, untel.heuresPrevuesPourUE(uml));
    }
	 @Test
    public void testArrondiInferieur(){
        // 3 TP = 2,25 -> 2
        untel.ajouteEnseignement(uml, 0, 0, 3);
        assertEquals(2, untel.heuresPrevues());
    }
	@Test
    public void testHeuresPrevuesPlusieursUE(){


        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteEnseignement(java, 10, 0, 0);

        assertEquals(25, untel.heuresPrevues());
        assertEquals(10, untel.heuresPrevuesPourUE(uml));

        assertEquals(15, untel.heuresPrevuesPourUE(java));
    }
	@Test
    public void testHeuresPrevuesPourUESansService(){
        assertEquals(0, untel.heuresPrevuesPourUE(uml));
    }
	@Test
    public void testSousService(){
        untel.ajouteEnseignement(uml, 0, 191, 0);
        assertTrue(untel.enSousService());
        untel.ajouteEnseignement(java, 0, 1, 0);
        assertFalse(untel.enSousService());
    }
	@Test
    public void testResteAPlanifierSansIntervention(){
        untel.ajouteEnseignement(uml, 10, 20, 30);
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(20, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(30, untel.resteAPlanifier(uml, TypeIntervention.TP));
    }
	@Test
    public void testResteAPlanifierSansService() {
        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.CM));
    }

    @Test
    public void testAjouteIntervention() {
        untel.ajouteEnseignement(uml, 10, 20, 30);
        untel.ajouteIntervention(inter(uml, TypeIntervention.TD, 5));
        assertEquals(15, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
    }
	@Test
    public void testInterventionAutreUENeComptePas() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteEnseignement(java, 0, 10, 0);
        untel.ajouteIntervention(inter(java, TypeIntervention.TD, 4));
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(6, untel.resteAPlanifier(java, TypeIntervention.TD));
    }
    @Test
    public void testInterventionTropLongue() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        assertThrows(IllegalArgumentException.class,
            () -> untel.ajouteIntervention(inter(uml, TypeIntervention.TD, 11)));
    }
    @Test
    public void testInterventionDepasseApresPlusieursAjouts() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteIntervention(inter(uml, TypeIntervention.TD, 6));
        assertThrows(IllegalArgumentException.class,
            () -> untel.ajouteIntervention(inter(uml, TypeIntervention.TD, 5)));
        assertEquals(4, untel.resteAPlanifier(uml, TypeIntervention.TD));}

    @Test
    public void testInterventionExactementLeReste() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        untel.ajouteIntervention(inter(uml, TypeIntervention.TD, 10));
        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD));
    }
    @Test
    public void testInterventionSansServicePrevu() {
        assertThrows(IllegalArgumentException.class,
            () -> untel.ajouteIntervention(inter(uml, TypeIntervention.CM, 1)));
    }
    @Test
    public void testInterventionMauvaisType(){
        untel.ajouteEnseignement(uml, 0, 10, 0);
        assertThrows(IllegalArgumentException.class,
            () -> untel.ajouteIntervention(inter(uml, TypeIntervention.CM, 2)));}
}
