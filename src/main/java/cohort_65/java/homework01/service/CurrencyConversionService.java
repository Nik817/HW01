package cohort_65.java.homework01.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CurrencyConversionService {

    private final String fixerApiKey = "37f52fbc0e52a8a3e2b62a79cdfd2730";
    private final String fixerBaseUrl = "http://data.fixer.io/api/latest";

    public double convert(String from, String to, double amount) {
        return 0.0;
    }
}