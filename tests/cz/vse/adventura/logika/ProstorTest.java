package cz.vse.adventura.logika;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*******************************************************************************
 * Testovací třída ProstorTest slouží ke komplexnímu otestování
 * třídy Prostor
 *
 * @author    Jarmila Pavlíčková
 * @version   pro skolní rok 2016/2017
 */
public class ProstorTest
{
    //== Datové atributy (statické i instancí)======================================

    //== Konstruktory a tovární metody =============================================
    //-- Testovací třída vystačí s prázdným implicitním konstruktorem ----------

    //== Příprava a úklid přípravku ================================================

    //== Soukromé metody používané v testovacích metodách ==========================

    //== Vlastní testovací metody ==================================================

    /**
     * Testuje, zda je možné přejít mezi propojenými prostory
     * a ověřuje chování při pokusu o přístup k neexistujícímu sousednímu prostoru.
     *
     * Test inicializuje dvě instance třídy Prostor, které představují různé prostory:
     * "hala" (vstupní hala) a "bufet" (jídelna). Vytvoří obousměrné propojení
     * mezi těmito prostory. Poté testuje následující podmínky:
     *
     * 1. Přechod z "haly" do propojeného sousedního prostoru "bufet".
     * 2. Pokus o získání sousedního prostoru "pokoj", který neexistuje.
     *
     * Testované metody:
     * - Prostor.setVychod(Prostor sousedniProstor): Vytvoří propojení s jiným prostorem.
     * - Prostor.vratSousedniProstor(String nazevSousednihoProstoru): Vrátí sousední prostor.
     *
     * Očekávané výsledky:
     * - Při přechodu z "haly" do "bufetu" by měla metoda vrátit prostor "bufet".
     * - Při pokusu o získání neexistujícího prostoru ("pokoj") z "bufetu" by měla metoda vrátit null.
     */
    @Test
    public void testLzeProjit() {
        Prostor hala = new Prostor("hala", "vstupní hala budovy VŠE na Jižním městě");
        Prostor bufet = new Prostor("bufet", "bufet, kam si můžete zajít na svačinku");
        hala.setVychod(bufet);
        bufet.setVychod(hala);
        assertEquals(bufet, hala.vratSousedniProstor("bufet"));
        assertNull(bufet.vratSousedniProstor("pokoj"));
    }

    /**
     * Testuje, zda lze přidat věc do batohu a následně ověřit její přítomnost.
     * Test vytvoří instanci věci s názvem "vejce" a nastaví její vlastnosti.
     * Vytvoří prázdný batoh, přidá do něj vytvořenou věc a ověří, 
     * že věc byla úspěšně přidána pomocí kontrolní metody batohu.
     *
     * Podmínky testu:
     * 1. Batoh je na začátku prázdný.
     * 2. Přidávaná věc je přenosná.
     * 3. Po přidání je kontrolována přítomnost věci v batohu.
     *
     * Testované metody:
     * - Batoh.pridejVec(Vec vec): přidává věc do batohu.
     * - Batoh.jeVecVBatohu(String jmenoVeci): ověřuje přítomnost věci v batohu.
     *
     * Očekávání:
     * Test by měl potvrdit, že přidání bylo úspěšné, 
     * a že kontrola přítomnosti věci v batohu vrací hodnotu true.
     */
    @Test
    public void testLzePridatVecDoBatohu() {
        Vec vec = new Vec("vejce", true);
        Batoh batoh = new Batoh();
        batoh.pridejVec(vec);
        assertTrue(batoh.jeVecVBatohu("vejce"));
    }

    /**
     * Testuje, zda lze přidat nejvýše dvě věci do batohu.
     * Test ověřuje následující:
     * 1. Do batohu se přidá první věc "vejce1" a test potvrdí, že přidání bylo úspěšné.
     * 2. Do batohu se následně přidá druhá věc "vejce2" a opět se ověří úspěšnost.
     * 3. Pokus o přidání třetí věci "vejce3" by měl selhat, protože batoh pojme maximálně dvě věci.
     *
     * Testované metody:
     * - Batoh.pridejVec(Vec vec): přidává věc do batohu.
     *
     * Očekávání:
     * Přidání prvních dvou věcí do batohu vrátí hodnotu true,
     * zatímco přidání třetí věci vrátí hodnotu false.
     */
    @Test
    public void testLzePridatTriVeci() {
        Vec vec1 = new Vec("vejce1", true);
        Vec vec2 = new Vec("vejce2", true);
        Vec vec3 = new Vec("vejce3", true);
        Batoh batoh = new Batoh();
        assertTrue(batoh.pridejVec(vec1));
        assertTrue(batoh.pridejVec(vec2));
        assertFalse(batoh.pridejVec(vec3));
    }
}
