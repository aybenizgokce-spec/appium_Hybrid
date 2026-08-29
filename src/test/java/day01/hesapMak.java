package day01;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.TimeUnit;

public class hesapMak {
    AndroidDriver<AndroidElement> driver;
    // Android driver, Android cihazlar icin uretilmis ve ona gore ozellikleri eklenmis driver
// AppiumDriver<MobileElement> appiumDriver;

    // oncden tek bir driver vardi. o da appiumDriver di. zamanla appium kendini gelistirdi
// android icin ayri ios icin ayri ozellikleri bulunan driverlar uretti. IOSDriver<IOSElement> iosDriver;
    @Test
    public void hesapmak() throws MalformedURLException {
        DesiredCapabilities caps=new DesiredCapabilities();
        caps.setCapability(MobileCapabilityType.DEVICE_NAME,"Pixel 4 H");
        caps.setCapability(MobileCapabilityType.PLATFORM_NAME,"Android");
        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION,"10.0");
        caps.setCapability(MobileCapabilityType.AUTOMATION_NAME,"UiAutomator2");//android kullandığımız için UiAutomator2, IOOS için xCUITest kullanılır
        caps.setCapability(MobileCapabilityType.APP,"C:\\Users\\ayben\\IdeaProjects\\Appium_Hybrid\\Apps\\Calculator_9.2+(941607204)_APKPure.apk");
        //caps.setCapability(MobileCapabilityType.APP,"C:\\Users\\ayben\\IdeaProjects\\Appium_Hybrid\\Apps\\Apk+Bilgisi_2.5.3_apkcombo.com.apk");

        driver=new AndroidDriver<AndroidElement>(new URL("http://127.0.0.1:4723/wd/hub"),caps);
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);

        // kullanici gerekli kurulumlari yapar
// uygulamanin yuklendigini dogrular(isInstalled)
// uygulamanin acildigini dogrular
// 400 un 3 katininin 1200 oldugunu hesap makinasindan dogrulayalim
        Assert.assertTrue(driver.isAppInstalled("com.google.android.calculator"));
        Assert.assertTrue(driver.findElementById("com.google.android.calculator:id/clr").isDisplayed());

        //400'un 3 katının 1200 olduğunu hesap makinesinden doğrulayalım
        driver.findElementByAccessibilityId("4").click();
        driver.findElementByAccessibilityId("0").click();
        driver.findElementByAccessibilityId("0").click();
        driver.findElementByAccessibilityId("multiply").click();
        driver.findElementByAccessibilityId("3").click();
        driver.findElementByAccessibilityId("equals").click();
        String islemSonucu=driver.findElementById("com.google.android.calculator:id/result_final").getText();
        int expectedResult=1200;
        Assert.assertEquals(Integer.parseInt(islemSonucu),expectedResult);


    }
}
