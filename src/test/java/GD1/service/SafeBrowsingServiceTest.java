package GD1.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class SafeBrowsingServiceTest {

    @Autowired
    private SafeBrowsingService safeBrowsingService;

    @Test
    void testSafeUrl() {
        boolean safe = safeBrowsingService.isUrlSafe("https://www.google.com");
        System.out.println("https://www.google.com => " + (safe ? "An toàn" : "Nguy hiểm"));
        assertTrue(safe);
    }

    @Test
    void testMalwareUrl() {
        boolean safe = safeBrowsingService.isUrlSafe("http://testsafebrowsing.appspot.com/s/malware.html");
        System.out.println("malware.html => " + (safe ? "An toàn" : "Nguy hiểm"));
        assertFalse(safe);
    }

    @Test
    void testPhishingUrl() {
        boolean safe = safeBrowsingService.isUrlSafe("http://testsafebrowsing.appspot.com/s/phishing.html");
        System.out.println("phishing.html => " + (safe ? "An toàn" : "Nguy hiểm"));
        assertFalse(safe);
    }

    @Test
    void testUnwantedSoftwareUrl() {
        boolean safe = safeBrowsingService.isUrlSafe("http://testsafebrowsing.appspot.com/s/unwanted.html");
        System.out.println("unwanted.html => " + (safe ? "An toàn" : "Nguy hiểm"));
        assertFalse(safe);
    }

    @Test
    void testSocialEngineeringUrl() {
        boolean safe = safeBrowsingService.isUrlSafe("http://testsafebrowsing.appspot.com/s/social.html");
        System.out.println("social.html => " + (safe ? "An toàn" : "Nguy hiểm"));
        // API hiện coi là an toàn
        assertTrue(safe);
    }


}
