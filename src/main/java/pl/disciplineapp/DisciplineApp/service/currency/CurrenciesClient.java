package pl.disciplineapp.DisciplineApp.service.currency;

import pl.disciplineapp.DisciplineApp.dto.external.CurrencyRate;

import java.util.List;


public interface CurrenciesClient {

    List<CurrencyRate> getCurrenciesRates(String baseCurrency, List<String> currencies);
}
