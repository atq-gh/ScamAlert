package GD1.service;

import org.springframework.stereotype.Service;

@Service
public class UrlCheckService {

    private final SafeBrowsingService safeBrowsingService;
    private final VirusTotalService virusTotalService;

    public UrlCheckService(SafeBrowsingService safeBrowsingService, VirusTotalService virusTotalService) {
        this.safeBrowsingService = safeBrowsingService;
        this.virusTotalService = virusTotalService;
    }

    public String checkUrl(String url) {
        // Google Safe Browsing
        boolean safeGoogle = safeBrowsingService.isUrlSafe(url);

        // VirusTotal chi tiết (có engine nào báo malicious)
        String virusTotalResult = virusTotalService.checkUrlDetailed(url);

        // Kết hợp kết quả từ Google và VirusTotal
        StringBuilder result = new StringBuilder();

        if (!safeGoogle) {
            result.append("Google Safe Browsing phát hiện nguy hiểm\n");
        } else {
            result.append("Google Safe Browsing: Không phát hiện nguy hiểm\n");
        }

        result.append(virusTotalResult);

        return result.toString();
    }
}
