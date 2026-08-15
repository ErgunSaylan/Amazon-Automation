package stepDefinitions;

import Pages.CartPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import util.DriverFactory;
import org.openqa.selenium.WebDriver;

public class stepDefinitions{
    WebDriver driver = DriverFactory.getDriver();
    CartPage cart = new CartPage(driver);

    @When("click sidebar")
    public void clickSidebar() {
        cart.clickSidebar();
    }

    @Then("click tümünü görüntüle")
    public void clickTümünüGörüntüle() {
        cart.clickTümü();
    }

    @When("click Kırtasiye")
    public void clickKırtasiye() {
        cart.clickKırtasiye();
    }

    @When("click kalem")
    public void clickKalem() {
        cart.clickKalem();
    }

    @When("click kuruboya")
    public void clickKuruboya() {
        cart.clickKuruboya();
    }

    @When("click versatil kalemler")
    public void clickVersatilKalemler() {
        cart.clickVersatil();
    }

    @When("filter pentel")
    public void filterPentel() {
        cart.filterPentel();
    }

    @When("click filter")
    public void clickFilter() {
        cart.clickFilter();
    }

    @Then("click low to expensive")
    public void clickLowToExpensive() {
        cart.clickLowToExpensive();
    }

    @When("click first product")
    public void clickFirstProduct() {
        cart.clickFirstProduct();
    }

    @When("click cart Icon")
    public void clickCartIcon() {
        cart.clickCartIcon();
    }

    @When("click sepete ekle")
    public void clickSepeteEkle() {
        cart.clickSepeteEkle();
    }

    @Given("user at home page")
    public void userAtHomePage() {
        cart.userAtHomePage();
    }

    @When("click search bar")
    public void clickSearchBar() {
        cart.clickSearchBar();
    }

    @Then("write kalem")
    public void writeKalem() {
        cart.clickWritekalem();
    }

    @Then("click search icon")
    public void clickSearchIcon() {
        cart.clickSearchIcon();
    }

    @When("click versatil kalemler filter")
    public void clickVersatilKalemlerFilter() {
        cart.clickVersatilkalemlerFilter();
    }

    @When("click daha fazla görüntüle")
    public void clickDahaFazlaGörüntüle() {
        cart.clickDahaFazlaGörüntüle();
    }

    @Then("click pentel")
    public void clickPentel() {
        cart.clickPentel();
    }

    @When("reject cookies")
    public void rejectCookies() {
        cart.rejectCookies();
    }

    @Then("write {string}")
    public void write(String data ) {
        cart.write(data);
    }


    @Then("click edebiyat")
    public void clickEdebiyat() {
        cart.Edebiyat();
    }

    @When("filter klasikler")
    public void filterKlasikler() {
        cart.filterKlasikler();
    }


    @When("click tum sonuclar")
    public void clickTumSonuclar() {
        cart.clickTumSonuclar();
    }

    @Then("click for book details")
    public void clickForBookDetails() {
        cart.clickBook();
    }

    @Then("click plus icon")
    public void clickPlusIcon() {
        cart.plusIcon();
    }

    @When("come back")
    public void comeBack() {
        cart.comeBack();
    }

    @When("click booktwo for details")
    public void clickBooktwoForDetails() {
        cart.bookTwo();
    }

    @Then("click minus icon")
    public void clickMinusIcon() {
        cart.minusIcon();
    }

    @When("click garbage")
    public void clickGarbage() {
        cart.clickGarbage();
    }

    @When("click  dyanmic sepete ekle")
    public void clickDyanmicSepeteEkle() {
        cart.clickDynamicSepeteEkle();
    }

    @Then("click  dyanmic index sepete ekle")
    public void clickDyanmicIndexSepeteEkle() {
        cart.clickDynamicIndexSepeteEkle();

    }
}
