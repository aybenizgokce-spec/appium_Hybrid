package day02;

import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.remote.MobileCapabilityType;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class arabam {
    AndroidDriver<AndroidElement> driver;

    @BeforeTest
    public void setup() throws MalformedURLException {
        DesiredCapabilities caps=new DesiredCapabilities();
        caps.setCapability(MobileCapabilityType.DEVICE_NAME,"Pixel 4 H");
        caps.setCapability(MobileCapabilityType.PLATFORM_NAME,"Android");
        caps.setCapability(MobileCapabilityType.PLATFORM_VERSION,"10.0");
        caps.setCapability(MobileCapabilityType.AUTOMATION_NAME,"UiAutomator2");//android kullandığımız için UiAutomator2, IOOS için xCUITest kullanılır
        caps.setCapability(MobileCapabilityType.APP, "C:\\Users\\ayben\\IdeaProjects\\Appium_Hybrid\\Apps\\arabam.com_6.0.4_APKPure.apk");
        caps.setCapability("appPackage","com.dogan.arabam");
        caps.setCapability("appWaitActivity", "*");

        driver=new AndroidDriver<AndroidElement>(new URL("http://127.0.0.1:4723/wd/hub"),caps);
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
}
    @Test
    public void test01() throws InterruptedException {
        // uygulamanin basarili bir sekilde yuklendigi dogrulanir
        Assert.assertTrue(driver.isAppInstalled("com.dogan.arabam"));

        // uygulamanin basarili bir sekilde acildigi dogrulanir
        Assert.assertTrue(driver.findElementById("com.dogan.arabam:id/viewBackground").isDisplayed());

        // alt menuden ilan ara butonuna tiklanir
        driver.findElementById("com.dogan.arabam:id/clAdvertSearch").click();
        driver.findElementByXPath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.dogan.arabam:id/recyclerViewCategory\"]/android.view.ViewGroup[1]").click();

        // kategori olarak otomobil secilir
        Thread.sleep(3000);
        TouchAction action1 = new TouchAction<>(driver);
        action1.press(PointOption.point(500, 1800))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
                .moveTo(PointOption.point(500, 500))
                .release()
                .perform();

// 2. Kaydırma hamlesi (Garantilemek için)
        TouchAction action2 = new TouchAction<>(driver);
        action2.press(PointOption.point(500, 1800))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
                .moveTo(PointOption.point(500, 500))
                .release()
                .perform();
        // arac olarak Volkswagen secilir
        driver.findElementByXPath("//*[@text='Volkswagen']").click();
        // arac markasi olarak passat secilir
        driver.findElementByXPath("//android.widget.TextView[@resource-id=\"com.dogan.arabam:id/textViewBrowseCategory\" and @text=\"Passat\"]").click();

        // 1.4 TSI BlueMotion secilir
        driver.findElementByXPath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.dogan.arabam:id/recyclerViewBrowseCategories\"]/android.widget.LinearLayout[2]").click();

        // Paket secimi comfortline yapilir
        driver.findElementByXPath("//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.dogan.arabam:id/recyclerViewBrowseCategories\"]/android.widget.LinearLayout[1]").click();

        // Ucuzdan pahaliya siralama yaparak filtreleme yapilir
        driver.findElementById("com.dogan.arabam:id/constraintLayoutSorting").click();
        driver.findElementByXPath("(//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.dogan.arabam:id/recyclerViewSortTypes\"]/android.widget.RelativeLayout[@resource-id=\"com.dogan.arabam:id/rlytBottomSheet\"])[2]").click();

        // Gelen en ucuz aracin 500.000 tl den buyuk oldugu dogrulanir
// İlanı tıklamadan hemen önce taze bir şekilde bulup tıklatalım ki StaleElement almayalım
        driver.findElementByXPath("(//android.view.ViewGroup[@resource-id=\"com.dogan.arabam:id/clItemAdvertList\"])[1]").click();
        TouchAction tapAction = new TouchAction<>(driver);
        tapAction.tap(PointOption.point(500, 300)).perform();
        String actualResult=driver.findElementById("com.dogan.arabam:id/textViewAdvertDetailPrice").getText();
        String arabaninFiyati=actualResult.replaceAll("\\D","");
        int actualResultSon=Integer.parseInt(arabaninFiyati);
        Assert.assertTrue(actualResultSon>500000);

    }
}