package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.KiwiPage;
import utilities.Driver;
import utilities.ReusableMethods;

public class Kiwi {
    AndroidDriver<AndroidElement> driver= Driver.getAndroidDriver();
    KiwiPage page=new KiwiPage();
    @Test
    public void KiwiTest() throws InterruptedException {
        // uygulamanin yuklendigi dogrulanir
        Assert.assertTrue(driver.isAppInstalled("com.skypicker.main"));
// uygulamanin basariyla acildigi dogrulanir
        Assert.assertTrue(page.misafirButonu.isDisplayed());
        Thread.sleep(2000);
        // misafir olarak devam et e tiklanir
        page.misafirButonu.click();
        Thread.sleep(2000);

        // ardindan gelecek olan 3 adimda da yesil butona basilarak devam edilir
        for (int i = 0; i <4 ; i++) {
            ReusableMethods.koordinatTiklamaMethodu(550,2050,500);
        }

// Trip type, one way olarak secilir

    }



}
