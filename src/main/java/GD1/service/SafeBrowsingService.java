package GD1.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SafeBrowsingService {

    @Value("${google.api.key}")
    private String apiKey;

    private final String API_URL = "https://safebrowsing.googleapis.com/v4/threatMatches:find?key=";

    public boolean isUrlSafe(String url) {
        RestTemplate restTemplate = new RestTemplate();

        String requestJson = "{"
                + "\"client\": {\"clientId\": \"your-app\", \"clientVersion\": \"1.0\"},"
                + "\"threatInfo\": {"
                + "  \"threatTypes\": [\"MALWARE\", \"SOCIAL_ENGINEERING\", \"UNWANTED_SOFTWARE\"],"
                + "  \"platformTypes\": [\"ANY_PLATFORM\"],"
                + "  \"threatEntryTypes\": [\"URL\"],"
                + "  \"threatEntries\": [{\"url\": \"" + url + "\"}]"
                + "}}";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(requestJson, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(API_URL + apiKey, entity, String.class);

        return !response.getBody().contains("matches"); // true = an toàn
    }
}
