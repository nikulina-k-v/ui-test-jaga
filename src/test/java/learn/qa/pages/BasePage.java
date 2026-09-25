package learn.qa.pages;

import com.codeborne.selenide.Selenide;

public abstract class BasePage {

    protected final long WAIT_TIME_AVERAGE_MILLIS = 10000;
    protected final long WAIT_TIME_AVERAGE_SEC = 10;

    public void refreshPage() {
        Selenide.refresh();
        waitFor(WAIT_TIME_AVERAGE_MILLIS);
    }

    public void waitFor(long milliseconds) {
        long currentTime = System.currentTimeMillis();
        while(System.currentTimeMillis() < currentTime + milliseconds) {};
    }
}
