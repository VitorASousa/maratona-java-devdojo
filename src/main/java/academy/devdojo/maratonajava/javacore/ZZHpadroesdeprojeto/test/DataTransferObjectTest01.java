package academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.test;

import academy.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.domain.*;

public class DataTransferObjectTest01 {
    public static void main(String[] args) {

        AirCraft airCraft = new AirCraft("BOING-007");
        Country country = Country.BRAZIL;
        Currency currency = CurrencyFactory.newCurrency(country);
        Person person = Person.PersonBuilder.builder().firstName("Vitor").lastName("Sousa").build();

        ReportDto reportDto = ReportDto.ReportDtoBuilder.builder()
                .aircraftName(airCraft.getName())
                .country(country).currency(currency)
                .personName(person.getFirstName() + " " + person.getLastName())
                .build();

        System.out.println(reportDto);

    }
}
