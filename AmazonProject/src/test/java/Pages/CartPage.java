package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {
    WebDriver driver;
    util.ElementHelper elementHelper;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.elementHelper = new util.ElementHelper(driver);
    }

    By sidebar = By.xpath("//span[@class='hm-icon-label']");
    By tumu = By.cssSelector("a[aria-label='Tüm Kategoriyi Görüntüle']");
    By kırtasiye = By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > div:nth-child(4) > div:nth-child(17) > section:nth-child(2) > ul:nth-child(2) > li:nth-child(1) > a:nth-child(1)");
    By kalem = By.xpath("//a[contains(text(),'Kalemler ve Yazı Malzemeleri')]");
    By kuruBoya = By.xpath("//a[@title='Kurşun ve Kuru Boya Kalemler']//div[@class='a-section octopus-pc-category-card-v2-shield']");
    By versatil = By.xpath("//a[@title='Versatil Kalem Uçları']//div[@class='a-section octopus-pc-category-card-v2-shield']");
    By pentel = By.xpath("//span[@class='a-size-base a-color-base'][normalize-space()='Pentel']");
    By filter = By.xpath("//span[@class='a-dropdown-label']");
    By low = By.id("s-result-sort-select_1");
    By first = By.xpath("//span[contains(text(),'Pentel Ax127W S Fiesta Ii (0.7 mm) Mekanik Kurşun ')]");
    By add = By.xpath("//input[@id='add-to-cart-button']");
    By cartIcon = By.xpath("//span[@class='nav-line-1'][contains(text(),'Alışveriş')]");
    By searchBar = By.xpath("//input[@id='twotabsearchtextbox']");
    By searchIcon = By.xpath("//input[@id='nav-search-submit-button']");
    By versatilkalemler = By.xpath("//span[@class='a-size-base a-color-base'][normalize-space()='Versatil Kalemler']");
    By dahaFazlaGoruntule = By.xpath("//a[@aria-label='Daha fazlasını gör, Markalar']//span[@class='a-expander-prompt'][contains(text(),'Daha fazlasını gör')]");
    By pentel1 = By.xpath("//span[contains(text(),'Pentel')]");
    By reject = By.cssSelector("[data-action='banner-reject-all']");
    By kategoriyeGoreRight = By.xpath("//div[@id='sobe_d_b_ms_9-carousel-viewport-container']//button[@class='sl-sobe-carousel-goto-nextpage'][contains(text(),'❯')]");
    By kategoriyeGoreLeft = By.xpath("//div[@id='sobe_d_b_ms_9-carousel-viewport-container']//button[@class='sl-sobe-carousel-goto-prevpage'][contains(text(),'❮')]");
    By edebiyat = By.xpath("//img[@alt='Edebiyat ve Kurgu']");
    By klasikler = By.xpath("//span[@dir='auto'][normalize-space()='Klasikler']");
    By tumSonuclar = By.xpath("//span[@class='a-size-medium a-color-link a-text-bold']");
    By book = By.xpath("//span[contains(text(),'İrade Eğitimi - Hasan Ali Yücel Klasikleri')]");
    By book2 = By.xpath("//span[normalize-space()='Öteki']");
    By plusIcon = By.xpath("//span[@class='a-icon a-icon-small-add']");
    By minusIcon = By.xpath("//span[@class='a-icon a-icon-small-remove']");
    By garbage = By.xpath("//span[@class='a-icon a-icon-small-trash']");
    By sokrates = By.xpath("//img[@alt='Sokrates’in Savunması: Euthyphron, Apologia, Kriton, Phaidon - Hasan Ali Yücel Klasikler Dizisi']");


    public void clickSidebar() {
        driver.findElement(sidebar).click();
    }

    public void clickTümü() {
        driver.findElement(tumu).click();
    }


    public void clickKırtasiye() {
        driver.findElement(kırtasiye).click();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickKalem() {
        driver.findElement(kalem).click();
    }

    public void clickKuruboya() {
        driver.findElement(kuruBoya).click();
    }

    public void clickVersatil() {
        driver.findElement(versatil).click();
    }

    public void filterPentel() {
        driver.findElement(pentel).click();
    }

    public void clickFilter() {
        driver.findElement(filter).click();
    }

    public void clickLowToExpensive() {
        driver.findElement(low).click();
    }

    public void clickFirstProduct() {
        driver.findElement(first).click();
    }

    public void clickSepeteEkle() {
        driver.findElement(add).click();
    }

    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }

    public void userAtHomePage() {
        driver.get("https://www.amazon.com.tr/");
    }

    public void clickSearchBar() {
        driver.findElement(searchBar).click();
    }

    public void clickWritekalem() {
        elementHelper.findElement(searchBar).sendKeys("Kalem");
    }

    public void clickSearchIcon() {
        driver.findElement(searchIcon).click();
    }

    public void clickVersatilkalemlerFilter() {
        driver.findElement(versatilkalemler).click();
    }

    public void clickDahaFazlaGörüntüle() {
        driver.findElement(dahaFazlaGoruntule).click();
    }

    public void clickPentel() {
        driver.findElement(pentel1).click();
    }

    public void rejectCookies() {
        driver.findElement(reject).click();
    }

    public void write(String data) {
        elementHelper.findElement(searchBar).sendKeys("Kitap");
    }

    public void Edebiyat() {
        JavascriptExecutor jsx0 = (JavascriptExecutor) driver;
        jsx0.executeScript("window.scrollBy(0,1500)", "");
        driver.findElement(edebiyat).click();
    }

    public void filterKlasikler() {
        driver.findElement(klasikler).click();
    }


    public void clickTumSonuclar() {
        driver.findElement(tumSonuclar).click();
    }

    public void clickBook() {
        driver.findElement(book).click();
    }

    public void plusIcon() {
        driver.findElement(plusIcon).click();
    }

    public void comeBack() {
        driver.navigate().back();
        driver.navigate().back();
        driver.navigate().back();
    }

    public void bookTwo() {
        driver.findElement(book2).click();
    }

    public void minusIcon() {
        driver.findElement(minusIcon).click();
    }

    public void clickGarbage() {
        driver.findElement(garbage).click();
    }

    public void clickDynamicSepeteEkle() {
        int addedCount = 0;

        boolean bookExists = driver.findElements(book).size() > 0;
        boolean book2Exists = driver.findElements(book2).size() > 0;
        boolean sokratesExists = driver.findElements(sokrates).size() > 0;

        if (bookExists) {
            driver.findElement(book).click();
            if (driver.findElements(add).size() > 0) {
                driver.findElement(add).click();
                addedCount++;
                System.out.println("Book sepete eklendi.");
            }
            driver.navigate().back();
            driver.navigate().back();
        }

        if (book2Exists) {
            driver.findElement(book2).click();
            if (driver.findElements(add).size() > 0) {
                driver.findElement(add).click();
                addedCount++;
                System.out.println("Book2 sepete eklendi.");
            }
            driver.navigate().back();
            driver.navigate().back();
        }


        if (bookExists && book2Exists && sokratesExists) {
            driver.findElement(sokrates).click();
            if (driver.findElements(add).size() > 0) {
                driver.findElement(add).click();
                addedCount++;
                System.out.println("Sokrates sepete eklendi.");
            }
        }

        if (addedCount == 0) {
            System.out.println("Hiçbir ürün eklenmedi, sepete ürün eklemeden gidiliyor.");
        }

    }

    public void clickDynamicIndexSepeteEkle() {
        int addedCount = 0;

        for (int i = 2; i <= 10; i++) {
            // XPath ile i. ürünü seç
            String productXPath = "(//img[@class='s-image'])[" + i + "]";

            // Ürün mevcut mu kontrol et
            if (driver.findElements(By.xpath(productXPath)).size() > 0) {
                driver.findElement(By.xpath(productXPath)).click();

                // "Sepete Ekle" butonu var mı kontrol et
                if (driver.findElements(By.id("add-to-cart-button")).size() > 0) {
                    driver.findElement(By.id("add-to-cart-button")).click();
                    addedCount++;
                    System.out.println(i + ". ürün sepete eklendi.");

                    // 3 ürün eklendiyse döngüyü bitir
                    if (addedCount == 3) {
                        System.out.println("Toplam 3 ürün başarıyla sepete eklendi.");
                        break;
                    }

                    // Ürün eklendiyse, listeye geri dön
                    driver.navigate().back();
                    driver.navigate().back();
                } else {
                    System.out.println(i + ". üründe 'sepete ekle' butonu yok. Geri dönülüyor...");
                    driver.navigate().back();
                    driver.navigate().back();
                }
            } else {
                System.out.println(i + ". ürün bulunamadı.");
            }
        }

// Son kontrol: Eğer 10. ürüne kadar denendi ama 3 ürün eklenemediyse
        if (addedCount < 3) {
            System.out.println("Aramaya rağmen sadece " + addedCount + " ürün sepete eklenebildi.");
        }

    }
}