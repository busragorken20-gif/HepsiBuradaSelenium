package hepsiburada.scenarios;

import hepsiburada.base.DriverManager;
import hepsiburada.utils.Methods;
import hepsiburada.utils.WaitUtils;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;

import java.util.List;

public class AddToCart extends DriverManager {
    WaitUtils waitUtils;

    public AddToCart() {
        this.waitUtils = new WaitUtils();
    }

    public int productId = 0;
    public int brandId = 0;
    public String productTitle;
    public String bagDetailText;
    public String detailProductHeader;
    public String filterValue;
    public String filterResults;
    public int searchResultsSize;
    public String filterResultsValues;

    // Parametrelerim ve XPath/id/cssSelector'ler (Locater)
    public final String searchInput = "dizüstü bilgisayar"; // Aratılacak text
    public final By searchField = By.cssSelector("input[data-test-id='search-bar-input']"); // Arama çubuğu
    public final By searchResults = By.cssSelector("li[id*='i']"); // Arama sonrasında dönen sonuçlar
    public final By searchResultsHeader = By.cssSelector("h1[data-test-id='header-h1']"); // Aratılan textin Header'daki konumu
    public final By brandsFilters = By.cssSelector("input[name='markalar']"); // Marka Filtresi
    public final By brandsVisible = By.xpath("//div//div//label//input[@type='checkbox'][@name='markalar']"); // Marka Filtreleri Konum
    public final By usedFilters = By.xpath("//button//div//div[text()= 'Marka']"); // Kullanılan Filrenin Türü
    public final By productDetailPath = By.xpath("//ul//li[contains(@id,'i" + productId + "')]//article//div//a[not(@target='_blank') or not(@target)]"); // Filte sonrası sonuç silesindeki ürün detay link
    public final By detailTitlePath = By.cssSelector("a[data-test-id='brand']"); // Detay sayfasındaki ürünün title'ı
    public final By addToCardPath = By.cssSelector("button[data-test-id='addToCart']"); // Sepete Ekle butonu
    public final By toBagPath = By.xpath("//div//button[text()='Sepete git']"); // Sepete git butonu

    // Çerezleri Kapat
    public void closedToCookies() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("""
                    const host = document.querySelector('efilli-layout-dynamic');
                    if(host){
                        const shadow = host.shadowRoot;
                        const btn = shadow.querySelector('[data-name="Accept Button"]');
                        if(btn){ btn.click(); }
                    }
                """);
    }


    // Arama Yapılır
    public void productsSearch(Methods method) {
        waitUtils.waitForClickable(searchField);
        method.sendKey(searchField, searchInput);
        waitUtils.getWait();
    }

    // Listenin en az 1 sonuç döndüğü doğrulanır
    public void verifySearchResults() {
        // Listenin en az 1 sonuç döndüğü doğrulanır
        waitUtils.waitForVisible(searchResults);
        List<WebElement> products = driver.findElements(searchResults);
        searchResultsSize = products.size();
        Assertions.assertTrue(searchResultsSize > 0, "Arama sonucu bulunamadı");
    }

    // Search edilen ürün adının sonuç sayfasında aratıldığının kontrolü
    public void verifyResultsHeader() {
        // Search edilen ürün adının sonuç sayfasında aratıldığının kontrolü
        waitUtils.waitForVisible(searchResultsHeader);
        String resultText = driver.findElement(searchResultsHeader).getText();
        Assertions.assertTrue(
                resultText.toLowerCase().contains(searchInput.toLowerCase()),
                "Aranan kelime header içinde bulunamadı"
        );
    }

    // Arama sonuç sayfasında ilk marka filtresine tıklanır
    public void selectFirstBrand() {
        waitUtils.waitForClickable(brandsVisible);
        List<WebElement> brands = driver.findElements(brandsFilters);
        if (brands.size() == 0) {
            throw new RuntimeException("Marka filtresi bulunamadı");
        }
        filterValue = brands.get(brandId).getAttribute("value");
        brands.get(brandId).click();
        driver.navigate().refresh();
    }

    // Seçilen filtrenin "Seçilen Filtreler" alanına geldiği kontrol edilir
    public void verifySelectedFltersFieldControl() {
        waitUtils.waitForClickable(usedFilters);
        WebElement usingFilters = driver.findElement(usedFilters);
        if (usingFilters.isDisplayed()) {
            String filterBrandName = usingFilters.getText().toLowerCase();
            Assertions.assertEquals("Marka".toLowerCase(), filterBrandName, "Marka filtresi seçilen markadan farklıdır");

        } else throw new RuntimeException("Marka filtrelenemedi");
    }

    // Filtre sonrası ürün listesinin güncellendiği kontrol edilir
    public void verifyFilters() {
        // Search ile Filtre sonrası listelenen ürünlerin sayılarının farklı geldiği kontrol edilir.
        waitUtils.waitForVisible(productDetailPath);
        WebElement filterResult = driver.findElement(productDetailPath);
        filterResultsValues = filterResult.getAttribute("title").toLowerCase();

        if (filterResultsValues.startsWith(filterValue.toLowerCase())) {

            filterResults = filterResultsValues.replaceFirst(filterValue.toLowerCase() + ".*", filterValue.toLowerCase());

        } else {

            throw new RuntimeException("Filtre doğrulamada bir hata oluştu");

        }
        Assertions.assertEquals(filterValue, filterResults, "Filtre sonrası liste güncellenemedi");
    }

    // Filtrelenen ürünlerden herhangi birinin detayına gidilir
    public void tooProductDetail(Methods method) {
        waitUtils.waitForClickable(productDetailPath);
        WebElement getTitle = driver.findElement(productDetailPath);
        productTitle = getTitle.getAttribute("title");
        method.clickElement(productDetailPath);
    }

    // Detayına gidilmek istenen ürünün detay sayfasına gidilebildiği kontrol edilir
    public void verifyToDetail(Methods method) {
        waitUtils.waitForVisible(detailTitlePath);
        WebElement detailTitle = driver.findElement(detailTitlePath);
        String detailTitleText = detailTitle.getText();

        if (productTitle.startsWith(detailTitleText)) {

            detailProductHeader = productTitle.substring(detailTitleText.length()).trim();

        } else {

            throw new RuntimeException("Detay sayfasındaki ürün farklıdır");

        }
        WebElement detailHeader = driver.findElement(By.xpath("//div//h1[text()='" + detailProductHeader + "']"));
        String detailHeaderText = detailHeader.getText();
        Assertions.assertEquals(productTitle, detailHeaderText);

    }

    // Ürün sepete eklenir
    public void addToCartTheBag(Methods method) {
        waitUtils.waitForClickable(addToCardPath);
        method.clickElement(addToCardPath);
    }

    // Sepete gidilir
    public void toBag(Methods method) {
        waitUtils.waitForClickable(toBagPath);
        method.clickElement(toBagPath);
    }

    // Ürünün sepete eklendiği doğrulanır
    public void verifyToBag() {
        waitUtils.waitForVisible(By.xpath("//div//a[text()='" + productTitle + "']"));
        By toBagDetail = By.xpath("//div//a[text()='" + productTitle + "']");
        WebElement detailBag = waitUtils.waitForVisible(toBagDetail);
        bagDetailText = detailBag.getText();
        Assertions.assertEquals(productTitle, bagDetailText);
        waitUtils.getWait();
    }
}