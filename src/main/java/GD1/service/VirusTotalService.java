package GD1.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;
import java.util.Iterator;
import java.util.Map;

@Service
public class VirusTotalService {

    //@Value("${virustotal.api.key}")
    private String apiKey;

    private final String API_URL = "https://www.virustotal.com/api/v3/urls";

    public String checkUrlDetailed(String url) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            ObjectMapper mapper = new ObjectMapper();

            HttpHeaders headers = new HttpHeaders();
            headers.set("x-apikey", apiKey);
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            // Bước 1: gửi URL để phân tích
            MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
            params.add("url", url);
            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(params, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(API_URL, request, String.class);
            String body = response.getBody();

            JsonNode root = mapper.readTree(body);
            String analysisId = root.path("data").path("id").asText();

            if (analysisId == null || analysisId.isEmpty()) {
                return "⚠️ Không lấy được dữ liệu từ VirusTotal. Vui lòng thử lại sau 25 giây.";
            }

            // Bước 2: encode URL đúng chuẩn
            String encodedUrl = Base64.getUrlEncoder().withoutPadding().encodeToString(url.getBytes());
            String urlInfo = API_URL + "/" + encodedUrl;

            // Bước 3: lấy kết quả chi tiết
            HttpEntity<Void> getRequest = new HttpEntity<>(headers);
            ResponseEntity<String> urlResponse = restTemplate.exchange(urlInfo, HttpMethod.GET, getRequest, String.class);

            JsonNode urlRoot = mapper.readTree(urlResponse.getBody());

            // Nếu trả về lỗi NotFoundError
            if (urlRoot.has("error")) {
                return "⚠️ VirusTotal chưa có dữ liệu cho URL này. Vui lòng thử lại sau 25 giây.";
            }

            JsonNode stats = urlRoot.path("data").path("attributes").path("last_analysis_stats");
            int maliciousCount = stats.path("malicious").asInt();
            int harmlessCount = stats.path("harmless").asInt();
            int suspiciousCount = stats.path("suspicious").asInt();
            int undetectedCount = stats.path("undetected").asInt();

            // Lấy chi tiết engine nào báo malicious
            JsonNode results = urlRoot.path("data").path("attributes").path("last_analysis_results");
            StringBuilder maliciousEngines = new StringBuilder();
            Iterator<Map.Entry<String, JsonNode>> fields = results.fields();
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> entry = fields.next();
                String engineName = entry.getKey();
                String category = entry.getValue().path("category").asText();
                if ("malicious".equalsIgnoreCase(category)) {
                    maliciousEngines.append(engineName).append(", ");
                }
            }

            if (maliciousCount > 0) {
                return "❌ Nguy hiểm: " + maliciousCount + " engine phát hiện (" 
                        + maliciousEngines.toString() + ") | "
                        + harmlessCount + " an toàn, "
                        + suspiciousCount + " nghi ngờ, "
                        + undetectedCount + " chưa phát hiện.";
            } else {
                return "✅ An toàn: " + harmlessCount + " engine báo an toàn | "
                        + suspiciousCount + " nghi ngờ, "
                        + undetectedCount + " chưa phát hiện.";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "⚠️ Lỗi khi kiểm tra URL với VirusTotal. Vui lòng thử lại sau 25 giây.";
        }
    }
}
