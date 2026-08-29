package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AllCurrencyPage;
import utilities.Driver;
import utilities.ReusableMethods;

import java.io.File;
import java.io.IOException;

public class AllCurrencyTest  {
    AndroidDriver<AndroidElement> driver= Driver.getAndroidDriver();
    AllCurrencyPage page=new AllCurrencyPage();
    @Test
    public void AllCUrrencyTest() throws InterruptedException, IOException {
        // all currency uygulamasinin yuklendigi dogrulanir
        Assert.assertTrue(driver.isAppInstalled("com.smartwho.SmartAllCurrencyConverter"));
        // uygulamanin acildigi dogrulanir
        Assert.assertTrue(page.uygulamaVarligiDogrulama.isDisplayed());
        // cevirmek istedigimiz para birimi Turk Lirasi olarak secilir
        page.cevrilenParaninUlkesi.click();
        Thread.sleep(2000);
        ReusableMethods.scrollWithUiScrollableAndClick("TRY");
        Thread.sleep(2000);
        // cevirilecek tutar tuslanir
        page.birSayisi.click();
        page.ucSifirSayisi.click();
        // cevirilecek olan para birimi Bangladesh para birimi olarak secilir
        page.cevirilecekParaninUlkesi.click();
        Thread.sleep(2000);
        ReusableMethods.scrollWithUiScrollableAndClick("BDT");
        Thread.sleep(2000);
        // cevrilen tutar screenshot olarak kaydedilir
        ReusableMethods.getScreenshot("TestSonucu");

        File screenshot = driver.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshot, new File("screenshot.jpg"));

        // Ardindan Turk Lirasinin Bangladesh parasi karsiligi olan degeri kaydedilir
        String turkLirasininBangladesKarsiligi=page.cikanSonuc.getText();

        // kullaniciya sms olarak bildirilir
        driver.sendSMS("44","Cevrilen paranin karsiligi: "+turkLirasininBangladesKarsiligi);
    }

}
