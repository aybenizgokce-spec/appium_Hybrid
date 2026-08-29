package pages;

import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;
import utilities.ReusableMethods;

import java.time.Duration;

public class KiwiPage {

    public KiwiPage() {
        // Appium 7.x sürümlerinde alt yapı elementlerinin tanınması için AppiumFieldDecorator kullanılır:
        PageFactory.initElements(new AppiumFieldDecorator(Driver.getAndroidDriver(), Duration.ofSeconds(15)), this);
    }

    @FindBy(xpath = "//*[@class='android.widget.Button'][4]")
    public WebElement misafirButonu;

    @FindBy(xpath = "//*[@text='One way']")
            public WebElement oneWayButonu;
    @FindBy(xpath = "//com.kiwi.android.shared.ui.view.base.picker.DialogComposeView/android.view.View/android.view.View/android.view.View[2]")
            public WebElement ikinciOneWayButonu;
    @FindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\\\"com.skypicker.main:id/compose_view_travel_form\\\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.TextView[@text=\\\"Diyarbakır\\\"]/android.view.View")
    public WebElement kalkisUlkesiSecenegi;
    @FindBy(xpath = "//android.view.View[@content-desc=\\\"Clear All\\\"]")
    public WebElement carpiIsareti;
    @FindBy(xpath = "//com.kiwi.android.shared.ui.view.base.picker.DialogComposeView/android.view.View/android.view.View/android.view.View[2]/android.view.View[1]/android.view.View/android.widget.Button")
    public WebElement ankaraSecildi;
    @FindBy(xpath = "//*[@text='Choose']")
    public WebElement cooseButonu;
   @FindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\\\"com.skypicker.main:id/compose_view_travel_form\\\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.TextView[@text=\\\"Anywhere\\\"]/android.view.View")
    public WebElement varisUlkesiSecenegi;
   @FindBy(xpath = "//com.kiwi.android.shared.ui.view.base.picker.DialogComposeView/android.view.View/android.view.View/android.view.View[2]/android.view.View[1]/android.view.View/android.widget.Button")
    public WebElement frankfurtSecildi;
   @FindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\\\"com.skypicker.main:id/compose_view_travel_form\\\"]/android.view.View/android.view.View/android.view.View[2]/android.widget.TextView[@text=\\\"Anytime\\\"]/android.view.View")
    public WebElement takvimSecenegi;
   @FindBy(xpath = "//android.widget.Button[@resource-id=\\\"com.skypicker.main:id/saveButton\\\"]")
    public WebElement setDateButonu;
   @FindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\\\"com.skypicker.main:id/compose_view_travel_form\\\"]/android.view.View/android.view.View/android.view.View[3]/android.widget.Button")
    public WebElement searchButonu;

    }


