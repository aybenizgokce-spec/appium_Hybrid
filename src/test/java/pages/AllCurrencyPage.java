package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class AllCurrencyPage {
    public AllCurrencyPage(){
        PageFactory.initElements((WebDriver) Driver.getAndroidDriver(), this);
    }
    @FindBy(xpath = "//*[@text='CURRENCY CONVERTER']")
    public WebElement uygulamaVarligiDogrulama;
    @FindBy(xpath = "//android.widget.Spinner[@resource-id=\"com.smartwho.SmartAllCurrencyConverter:id/SpinnerCurrencyA\"]")
    public WebElement cevrilenParaninUlkesi;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.smartwho.SmartAllCurrencyConverter:id/b1\"]")
    public WebElement birSayisi;
    @FindBy(xpath = "//android.widget.Button[@resource-id=\"com.smartwho.SmartAllCurrencyConverter:id/b000\"]")
    public WebElement ucSifirSayisi;
    @FindBy(xpath ="//android.widget.Spinner[@resource-id=\"com.smartwho.SmartAllCurrencyConverter:id/SpinnerCurrencyB\"]")
    public WebElement cevirilecekParaninUlkesi;
    @FindBy(xpath = "//android.widget.TextView[@resource-id=\"com.smartwho.SmartAllCurrencyConverter:id/EditTextCurrencyB\"]")
    public WebElement cikanSonuc;

}
