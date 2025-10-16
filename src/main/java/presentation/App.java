package presentation;

import java.time.Year;

import domain.entities.*;
import domain.enums.Country;
import domain.enums.Genre;
import domain.valueObjects.Email;
import domain.valueObjects.PhoneNumber;

public class App {
    
    public static void main(String[] args) {
        
        //Test

        Artist pinkFloyd = Artist.createArtist("Pink Floyd", Country.UNITED_KINGDOM);

        VinylRecords vr = VinylRecords.createVinylRecord("The Dark Side of the Moon", Year.of(1987), Genre.PROGRESSIVE_ROCK, 29.99, 100, pinkFloyd);
   
        Customer customer = Customer.createCustomer("John Doe", Email.createEmail("jane.d@gmail.com"), PhoneNumber.createPhoneNumber("+5545988023456"));

        System.out.println(vr);
        System.out.println(pinkFloyd);
        System.out.println(customer);
   
    }

}
