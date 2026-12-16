package pl.disciplineapp.DisciplineApp.service.currency;

import pl.disciplineapp.DisciplineApp.dto.response.CurrencyConversionResponse;

import java.math.BigDecimal;
import java.util.List;

public interface RatesCalculatorService {

    List<CurrencyConversionResponse> getConversions(BigDecimal amount, String baseCurrency, List<String> currencies);
}
