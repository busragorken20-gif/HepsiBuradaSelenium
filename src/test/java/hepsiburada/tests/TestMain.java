package hepsiburada.tests;

import hepsiburada.base.DriverManager;
import hepsiburada.scenarios.AddToCart;
import hepsiburada.utils.Methods;
import org.junit.jupiter.api.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestMain extends DriverManager {
    private static long startTime;
    AddToCart addToCart;
    DriverManager driverSetting = new DriverManager();
    Methods method = new Methods();

    @BeforeAll
    public static void firstStep() {
        startTime = System.currentTimeMillis();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         TEST SUITE BAŞLADI               ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║ Proje   : Hepsiburada Selenium           ║");
        System.out.println("║ Ortam   : Production                     ║");
        System.out.println("║ Tarayıcı: Chrome                         ║");
        System.out.println("║ OS      : " + System.getProperty("os.name") + "                     ║");
        System.out.println("║ Tarih   : " + java.time.LocalDateTime.now() + "  ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // Tarayıcı ve Ortamı ayağı kaldırma
    @BeforeEach
    public void setup(TestInfo testInfo) {
        // Web Drivers:
        // Chrome: 1
        // Edge: 2
        // Firefox: 3
        System.out.println("\n▶ Test başladı : " + testInfo.getDisplayName());
        System.out.println("  Zaman        : " + java.time.LocalTime.now());
        driverSetting.drivers(1, "Prod");
    }

    @Test
    public void addToCart() {
        init();
        // Sayfanın tam yüklenmesini bekle
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.jsReturnsValue("return document.readyState === 'complete'"));

        // Cookies varsa kapatır
        addToCart.closedToCookies();

        // İstenilen ürün aranır
        addToCart.productsSearch(method);
        // Listenin en az 1 sonuç döndüğü doğrulanır
        addToCart.verifySearchResults();
        // Search edilen ürün adının sonuç sayfasında aratıldığının kontrolü
        addToCart.verifyResultsHeader();
        // Arama sonuç sayfasında ilk marka filtresine tıklanır
        addToCart.selectFirstBrand();
        // Seçilen filtrenin "Seçilen Filtreler" alanına geldiği kontrol edilir
        addToCart.verifySelectedFltersFieldControl();
        // Filtre sonrası ürün listesinin güncellendiği kontrol edilir
        addToCart.verifyFilters();
        // Filtrelenen ürünlerden herhangi birinin detayına gidilir
        addToCart.tooProductDetail(method);
        // Detayına gidilmek istenen ürünün detay sayfasına gidilebildiği kontrol edilir
        addToCart.verifyToDetail(method);
        // Ürün sepete eklenir
        addToCart.addToCartTheBag(method);
        // Sepete gidilir
        addToCart.toBag(method);
        // Ürünün sepete eklendiği doğrulanır
        addToCart.verifyToBag();
    }

    // Test koşum sonrasında tarayıcı sayfasını kapatma
    @AfterEach
    public void tearDown(TestInfo testInfo) {
        System.out.println("✔ Test bitti   : " + testInfo.getDisplayName());
        System.out.println("  Zaman        : " + java.time.LocalTime.now());
        driver.quit();
    }

    @AfterAll
    public static void endStep() {
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         TEST SUITE TAMAMLANDI            ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║ Toplam Süre: " + duration / 1000 + " saniye" + "                   ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // Test class'larını çağırma
    public void init() {
        addToCart = new AddToCart();
    }
}