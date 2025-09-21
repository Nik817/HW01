package cohort_65.java.homework01;

import cohort_65.java.homework01.dto.ConversionRequest;
import cohort_65.java.homework01.dto.ConversionResponse;
import cohort_65.java.homework01.service.CurrencyConversionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CurrencyConverterController {

    @Autowired
    private CurrencyConversionService conversionService;

    @PostMapping("/convert-usd-eur")
    public ConversionResponse convertUsdToEur(@RequestBody ConversionRequest request) {
        double converted = conversionService.convert("USD", "EUR", request.getAmount());
        return new ConversionResponse(converted);
    }

    @PostMapping("/convert-eur-usd")
    public ConversionResponse convertEurToUsd(@RequestBody ConversionRequest request) {
        double converted = conversionService.convert("EUR", "USD", request.getAmount());
        return new ConversionResponse(converted);
    }
}