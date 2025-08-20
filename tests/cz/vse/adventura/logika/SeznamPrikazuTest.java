package cz.vse.adventura.logika;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*******************************************************************************
 * Testovací třída SeznamPrikazuTest slouží ke komplexnímu otestování třídy  
 * SeznamPrikazu
 * 
 * @author    Luboš Pavlíček
 * @version   pro školní rok 2016/2017
 */
public class SeznamPrikazuTest
{
    private Hra hra;
    private PrikazKonec prKonec;
    private PrikazJdi prJdi;
    private PrikazNapoveda prNapoveda;
    private PrikazPoloz prPoloz;
    private PrikazInventar prInventar;
    private PrikazPouzij prPouzij;
    private PrikazSeber prSeber;
    private PrikazVypis prVypis;

    /**
     * Inicializuje testovací prostředí pro třídu SeznamPrikazuTest.
     * Tato metoda je spuštěna před každým testovacím případem v rámci třídy,
     * což zajišťuje čerstvé nastavení pro konzistentní a izolované provádění testů.
     * <p>
     * Metoda inicializuje instance třídy `Hra` a s ní souvisejících příkazů,
     * včetně `PrikazKonec`, `PrikazJdi`, `PrikazNapoveda`, `PrikazPoloz`,
     * `PrikazInventar`, `PrikazPouzij`, `PrikazSeber` a `PrikazVypis`.
     * Tyto objekty se následně používají k usnadnění testování metod v rámci třídy SeznamPrikazuTest.
     */
    @BeforeEach
    public void setUp() {
        hra = new Hra();
        prKonec = new PrikazKonec(hra);
        prJdi = new PrikazJdi(hra.getHerniPlan(), hra.getBatoh(), hra);
        prNapoveda = new PrikazNapoveda(hra.getPlatnePrikazy());
        prPoloz = new PrikazPoloz(hra.getHerniPlan(), hra.getBatoh());
        prInventar = new PrikazInventar(hra.getBatoh());
        prPouzij = new PrikazPouzij(hra.getHerniPlan(), hra.getBatoh());
        prSeber = new PrikazSeber(hra.getHerniPlan(), hra.getBatoh());
        prVypis = new PrikazVypis(hra.getHerniPlan());
    }

    /**
     * Testuje vložení a vyhledávání příkazů v instanci třídy SeznamPrikazu.
     * Zajišťuje, že vložené příkazy lze správně vyhledat pomocí jejich klíčových slov.
     * Tato metoda ověřuje chování metod vlozPrikaz a vratPrikaz
     * při vytváření a přístupu k mapování příkazů.
     */
    @Test
    public void testVlozeniVybrani() {
        SeznamPrikazu seznPrikazu = new SeznamPrikazu();
        seznPrikazu.vlozPrikaz(prKonec);
        seznPrikazu.vlozPrikaz(prJdi);
        seznPrikazu.vlozPrikaz(prNapoveda);
        seznPrikazu.vlozPrikaz(prPoloz);
        seznPrikazu.vlozPrikaz(prInventar);
        seznPrikazu.vlozPrikaz(prPouzij);
        seznPrikazu.vlozPrikaz(prSeber);
        seznPrikazu.vlozPrikaz(prVypis);

        assertEquals(prKonec, seznPrikazu.vratPrikaz("konec"));
        assertEquals(prJdi, seznPrikazu.vratPrikaz("jdi"));
        assertEquals(prNapoveda, seznPrikazu.vratPrikaz("nápověda"));
        assertEquals(prPoloz, seznPrikazu.vratPrikaz("polož"));
        assertEquals(prInventar, seznPrikazu.vratPrikaz("inventář"));
        assertEquals(prPouzij, seznPrikazu.vratPrikaz("použij"));
        assertEquals(prSeber, seznPrikazu.vratPrikaz("seber"));
        assertEquals(prVypis, seznPrikazu.vratPrikaz("vypiš_info"));
    }
    
    /**
     * Testuje ověření platnosti příkazů zadaných uživatelem v instanci SeznamPrikazu.
     * Zajišťuje, že příkazy přidané do SeznamPrikazu jsou rozpoznány jako platné,
     * a zároveň ověřuje, že příkazy s nesprávným formátováním jsou označeny jako neplatné.
     */
    @Test
    public void testJePlatnyPrikaz() {
        SeznamPrikazu seznPrikazu = new SeznamPrikazu();
        seznPrikazu.vlozPrikaz(prKonec);
        seznPrikazu.vlozPrikaz(prJdi);
        seznPrikazu.vlozPrikaz(prNapoveda);
        seznPrikazu.vlozPrikaz(prPoloz);
        seznPrikazu.vlozPrikaz(prInventar);
        seznPrikazu.vlozPrikaz(prPouzij);
        seznPrikazu.vlozPrikaz(prSeber);
        seznPrikazu.vlozPrikaz(prVypis);

        assertTrue(seznPrikazu.jePlatnyPrikaz("konec"));
        assertTrue(seznPrikazu.jePlatnyPrikaz("jdi"));
        assertTrue(seznPrikazu.jePlatnyPrikaz("nápověda"));
        assertTrue(seznPrikazu.jePlatnyPrikaz("polož"));
        assertTrue(seznPrikazu.jePlatnyPrikaz("inventář"));
        assertTrue(seznPrikazu.jePlatnyPrikaz("použij"));
        assertTrue(seznPrikazu.jePlatnyPrikaz("seber"));
        assertTrue(seznPrikazu.jePlatnyPrikaz("vypiš_info"));

        assertFalse(seznPrikazu.jePlatnyPrikaz("Konec"));
        assertFalse(seznPrikazu.jePlatnyPrikaz("JDI"));
        assertFalse(seznPrikazu.jePlatnyPrikaz("napoveda"));
        assertFalse(seznPrikazu.jePlatnyPrikaz("poloz"));
        assertFalse(seznPrikazu.jePlatnyPrikaz("Inventář"));
        assertFalse(seznPrikazu.jePlatnyPrikaz("pouzij"));
        assertFalse(seznPrikazu.jePlatnyPrikaz("SEBER"));
        assertFalse(seznPrikazu.jePlatnyPrikaz("vypiš"));
    }

    /**
     * Testuje získání a ověření názvů příkazů obsažených v instanci SeznamPrikazu.
     * Ověřuje, že vrácené názvy odpovídají správně přidaným příkazům
     * a zároveň kontroluje, že názvy s jiným formátováním nejsou obsaženy.
     */
    @Test
    public void testNazvyPrikazu() {
        SeznamPrikazu seznPrikazu = new SeznamPrikazu();
        seznPrikazu.vlozPrikaz(prKonec);
        seznPrikazu.vlozPrikaz(prJdi);
        seznPrikazu.vlozPrikaz(prNapoveda);
        seznPrikazu.vlozPrikaz(prPoloz);
        seznPrikazu.vlozPrikaz(prInventar);
        seznPrikazu.vlozPrikaz(prPouzij);
        seznPrikazu.vlozPrikaz(prSeber);
        seznPrikazu.vlozPrikaz(prVypis);

        String nazvy = seznPrikazu.vratNazvyPrikazu();

        assertTrue(nazvy.contains("konec"));
        assertTrue(nazvy.contains("jdi"));
        assertTrue(nazvy.contains("nápověda"));
        assertTrue(nazvy.contains("polož"));
        assertTrue(nazvy.contains("inventář"));
        assertTrue(nazvy.contains("použij"));
        assertTrue(nazvy.contains("seber"));
        assertTrue(nazvy.contains("vypiš_info"));

        assertFalse(nazvy.contains("Konec"));
        assertFalse(nazvy.contains("JDI"));
        assertFalse(nazvy.contains("napoveda"));
        assertFalse(nazvy.contains("poloz"));
        assertFalse(nazvy.contains("Inventář"));
        assertFalse(nazvy.contains("pouzij"));
        assertFalse(nazvy.contains("SEBER"));
        assertFalse(nazvy.contains("Vypiš"));
    }
}
