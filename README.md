
<p align="center">
  <img src="docs/hepsiburada_logo.png" alt="Hepsiburada Logo" width="300"/>
</p>
<h1 align="center">Hepsiburada Selenium Test Otomasyonu</h1>
<p align="center">
  Hepsiburada e-ticaret platformu için geliştirilmiş uçtan uca UI test otomasyon projesi.
</p>

---

## İçindekiler

- [Proje Hakkında](#proje-hakkında)
- [Kullanılan Teknolojiler](#kullanılan-teknolojiler)
- [Proje Yapısı](#proje-yapısı)
- [Kurulum ve Çalıştırma](#kurulum-ve-çalıştırma)
- [Test Senaryosu](#test-senaryosu)
- [Varsayımlar](#varsayımlar)

---

## Proje Hakkında

Bu proje, Hepsiburada web sitesi üzerinde bir kullanıcının ürün arama, filtreleme ve sepete ekleme akışını otomatik olarak test etmek amacıyla geliştirilmiştir. Selenium WebDriver kullanılarak tarayıcı üzerinde uçtan uca (E2E) test koşumu gerçekleştirilmektedir.

---

## Kullanılan Teknolojiler

| Teknoloji | Versiyon | Açıklama |
|---|---|---|
| Java | 18 | Ana programlama dili |
| Selenium WebDriver | 4.41.0 | Tarayıcı otomasyon kütüphanesi |
| JUnit Jupiter | 5.9.2 | Test framework'ü |
| Maven | 3.x | Bağımlılık yönetimi ve build aracı |
| Chrome | 145.x | Test tarayıcısı |

---

## Proje Yapısı

```
src/
└── test/
    └── java/
        └── hepsiburada/
            ├── base/
            │   └── DriverManager.java       # WebDriver yönetimi
            ├── scenarios/
            │   └── AddToCart.java           # Test senaryoları ve locator'lar
            ├── tests/
            │   └── TestMain.java            # Test çalıştırıcı (JUnit)
            └── utils/
                ├── Methods.java             # Ortak aksiyonlar (click, sendKey)
                └── WaitUtils.java           # Bekleme metodları
```

---

## Kurulum ve Çalıştırma

### Gereksinimler

- Java 18 veya üzeri kurulu olmalıdır
- Maven kurulu olmalıdır
- Google Chrome tarayıcısı kurulu olmalıdır
- İnternet bağlantısı aktif olmalıdır

### Adımlar

**1. Projeyi klonlayın:**
```bash
git clone <repo-url>
cd hepsiburadaSelenium
```

**2. Bağımlılıkları indirin:**
```bash
mvn clean install
```

**3. Testleri çalıştırın:**
```bash
mvn test
```

### Tarayıcı Değiştirme

`TestMain.java` içindeki `setup()` metodunda tarayıcı seçimi yapılabilir:

```java
driverSetting.drivers(1, "Prod"); // 1: Chrome, 2: Edge, 3: Firefox
```

---

## Test Senaryosu

`addToCart` testi aşağıdaki adımları sırayla koşar:

```
1. Tarayıcı açılır, Hepsiburada ana sayfasına gidilir
2. Çerez bildirimi varsa kapatılır
3. Arama çubuğuna "dizüstü bilgisayar" yazılır ve aratılır
4. Arama sonuçlarının en az 1 ürün döndürdüğü doğrulanır
5. Sayfa başlığının aranan kelimeyi içerdiği kontrol edilir
6. İlk marka filtresine tıklanır
7. Seçilen filtrenin "Seçilen Filtreler" alanında göründüğü doğrulanır
8. Filtre sonrası ürün listesinin güncellendiği kontrol edilir
9. Listeden bir ürünün detay sayfasına gidilir
10. Detay sayfasındaki ürünün doğru ürün olduğu kontrol edilir
11. Ürün sepete eklenir
12. Sepet sayfasına gidilir
13. Ürünün sepette bulunduğu doğrulanır
```

---

## Varsayımlar

- Test koşumu sırasında **hepsiburada.com** erişilebilir durumdadır.
- Çerez bildirimi her oturumda görünebilir; bu nedenle `closedToCookies()` metodu JavaScript ile shadow DOM içindeki kabul butonunu hedef alır.
- Arama sonuçlarında **marka filtresi** her zaman mevcut olduğu varsayılmıştır.
- Filtre uygulandıktan sonra sayfa otomatik yenilenmektedir; bu davranış beklenen akışın bir parçasıdır.
- Ürün detay sayfasındaki başlık kontrolü, liste sayfasındaki ürün adının detay sayfasıyla örtüştüğü varsayımına dayanmaktadır.
- Tüm testler **Production** ortamında koşulmaktadır.
- Tarayıcı olarak varsayılan **Google Chrome** kullanılmaktadır.
- `WebDriverWait` timeout süresi **4 saniye** olarak ayarlanmıştır; ağ gecikmesi durumunda bu sürenin artırılması gerekebilir.

---

<p align="center">
  Geliştirici testleri Chrome 145 ve Java 18 ortamında koşulmuştur.
</p>
