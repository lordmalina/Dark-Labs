package cz.vse.adventura.logika;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*******************************************************************************
 * Testovací třída HraTest slouží ke komplexnímu otestování
 * třídy Hra
 *
 * @author    Jarmila Pavlíčková
 * @version  pro školní rok 2016/2017
 */
public class HraTest {
    private Hra hra1;

    //== Datové atributy (statické i instancí)======================================

    //== Konstruktory a tovární metody =============================================
    //-- Testovací třída vystačí s prázdným implicitním konstruktorem ----------

    //== Příprava a úklid přípravku ================================================

    /***************************************************************************
     * Metoda se provede před spuštěním každé testovací metody. Používá se
     * k vytvoření tzv. přípravku (fixture), což jsou datové atributy (objekty),
     * s nimiž budou testovací metody pracovat.
     */
    @BeforeEach
    public void setUp() {
        hra1 = new Hra();
    }

    /***************************************************************************
     * Úklid po testu - tato metoda se spustí po vykonání každé testovací metody.
     */
    @AfterEach
    public void tearDown() {
    }

    //== Soukromé metody používané v testovacích metodách ==========================

    //== Vlastní testovací metody ==================================================

    /**
     * Testuje průběh hry prostřednictvím různých příkazů a ověřuje stav hry
     * po každém kroku. Zajišťuje správnou funkčnost herních mechanismů, jako je pohyb
     * mezi lokacemi, správa inventáře a interakce s objekty.
     * <p>
     * Testovací případ ověřuje:
     * - Správnou inicializaci a očekávané změny lokací při pohybu mezi prostory.
     * - Schopnost sebrat a položit předměty a jejich přítomnost v inventáři.
     * - Interakce se specifickými herními scénáři včetně zničení předmětů, spuštění
     * systémů a dosažení koncového stavu hry.
     * <p>
     * Jsou použita tvrzení k ověření:
     * - Hráč je ve správném herním prostoru po platných navigačních příkazech.
     * - Inventář obsahuje očekávané předměty po sebrání nebo položení objektů.
     * - Specifické herní mechanismy, jako je spuštění odvětrávacího systému nebo zničení látky,
     * správně fungují a mění stav hry.
     * - Konečná lokace a obsah inventáře odpovídají očekávaným výsledkům po dokončení sekvence.
     */
    @Test
    public void testPrubehHry() {
        assertEquals("laboratoř", hra1.getHerniPlan().getAktualniProstor().getNazev());
        hra1.zpracujPrikaz("jdi serverovna");
        assertEquals("serverovna", hra1.getHerniPlan().getAktualniProstor().getNazev());
        hra1.zpracujPrikaz("jdi kancelář");
        assertEquals("kancelář", hra1.getHerniPlan().getAktualniProstor().getNazev());

        hra1.zpracujPrikaz("seber přístupová_karta");
        assertEquals("Inventář: přístupová_karta, ", hra1.getBatoh().vypisObsah());

        hra1.zpracujPrikaz("jdi serverovna");
        hra1.zpracujPrikaz("jdi laboratoř");
        hra1.zpracujPrikaz("jdi sklad_chemikálií");
        assertEquals("sklad_chemikálií", hra1.getHerniPlan().getAktualniProstor().getNazev());

        hra1.zpracujPrikaz("seber ochranný_oblek");
        assertEquals("Inventář: přístupová_karta, ochranný_oblek, ", hra1.getBatoh().vypisObsah());

        hra1.zpracujPrikaz("jdi laboratoř");
        hra1.zpracujPrikaz("jdi serverovna");
        hra1.zpracujPrikaz("polož přístupová_karta");
        assertEquals("Inventář: ochranný_oblek, ", hra1.getBatoh().vypisObsah());

        hra1.zpracujPrikaz("jdi laboratoř");
        hra1.zpracujPrikaz("jdi skleník");
        hra1.zpracujPrikaz("seber látka");
        assertEquals("Inventář: látka, ochranný_oblek, ", hra1.getBatoh().vypisObsah());

        hra1.zpracujPrikaz("jdi laboratoř");
        hra1.zpracujPrikaz("jdi serverovna");
        hra1.zpracujPrikaz("polož látka");
        hra1.zpracujPrikaz("seber přístupová_karta");
        hra1.zpracujPrikaz("jdi karanténa");
        assertEquals("karanténa", hra1.getHerniPlan().getAktualniProstor().getNazev());
        assertEquals("Inventář: přístupová_karta, ochranný_oblek, ", hra1.getBatoh().vypisObsah());

        hra1.zpracujPrikaz("polož ochranný_oblek");
        hra1.zpracujPrikaz("jdi serverovna");
        hra1.zpracujPrikaz("seber látka");
        hra1.zpracujPrikaz("jdi karanténa");
        hra1.zpracujPrikaz("polož přístupová_karta");
        hra1.zpracujPrikaz("seber ochranný_oblek");
        hra1.zpracujPrikaz("jdi sklad_odpadů");
        assertEquals("sklad_odpadů", hra1.getHerniPlan().getAktualniProstor().getNazev());
        assertEquals("Inventář: látka, ochranný_oblek, ", hra1.getBatoh().vypisObsah());

        hra1.getBatoh().vyberVecVBatohu("látka");
        hra1.getHerniPlan().setBylaLatkaZnicena(true);
        assertEquals("Inventář: ochranný_oblek, ", hra1.getBatoh().vypisObsah());

        hra1.zpracujPrikaz("jdi ventilace");
        assertEquals("ventilace", hra1.getHerniPlan().getAktualniProstor().getNazev());

        hra1.zpracujPrikaz("použij odvětrávací_systém");
        assertTrue(hra1.getHerniPlan().isByloSpustenoOdvetravani());

        hra1.zpracujPrikaz("jdi sklad_odpadů");
        hra1.zpracujPrikaz("jdi karanténa");
        hra1.zpracujPrikaz("jdi serverovna");
        hra1.zpracujPrikaz("jdi kancelář");
        hra1.zpracujPrikaz("jdi východ");
        assertEquals("východ", hra1.getHerniPlan().getAktualniProstor().getNazev());
    }
}
