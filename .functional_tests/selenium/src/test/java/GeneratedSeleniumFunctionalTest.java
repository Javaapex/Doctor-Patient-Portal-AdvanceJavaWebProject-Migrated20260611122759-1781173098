import io.github.bonigarcia.wdm.WebDriverManager;
import java.net.URI;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

class GeneratedSeleniumFunctionalTest {
    @Test
    void Legacy_route__admin_doctorjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/admin/doctor.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_edit_doctorjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/admin/edit_doctor.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_indexjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/admin/index.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_patientjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/admin/patient.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_view_doctorjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/admin/view_doctor.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_loginjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/admin_login.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__change_passwordjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/change_password.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_commentjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/doctor/comment.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_edit_profilejsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/doctor/edit_profile.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_indexjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/doctor/index.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_patientjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/doctor/patient.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_loginjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/doctor_login.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__indexjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/index.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__signupjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/signup.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__user_appointmentjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/user_appointment.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__user_loginjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/user_login.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__view_appointmentjsp_loads() throws Exception {
        String remoteUrl = System.getenv().get("SELENIUM_REMOTE_URL");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://127.0.0.1:58702");
        WebDriver driver;
        if (remoteUrl != null && !remoteUrl.isBlank()) {
            driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            driver = new org.openqa.selenium.chrome.ChromeDriver(options);
        }
        try {
            driver.get(baseUrl + "/view_appointment.jsp");
            String source = driver.getPageSource();
            assertFalse(source.contains("Service Unavailable"), "Detected 503 Service Unavailable");
            assertFalse(source.contains("Error 503"), "Detected 503 error page");
            assertNotNull(driver.findElement(By.tagName("body")));
        } finally {
            driver.quit();
        }
    }
}
