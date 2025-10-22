package presentation;


import java.util.List;

import domain.entities.*;
import domain.enums.Country;

import infrastructure.repositories.ArtistRepository;

public class App {
    
    public static void main(String[] args) {
        
        //Test

        Artist pinkFloyd = Artist.createArtist("Dire Straits", Country.UNITED_KINGDOM);

        ArtistRepository artistRepository = new ArtistRepository();

        artistRepository.save(pinkFloyd);

        //VinylRecords vr = VinylRecords.createVinylRecord("The Dark Side of the Moon", Year.of(1987), Genre.PROGRESSIVE_ROCK, 29.99, 100, pinkFloyd);
   
        //Customer customer = Customer.createCustomer("John Doe", Email.createEmail("jane.d@gmail.com"), PhoneNumber.createPhoneNumber("+5545988023456"));

        //System.out.println(vr);
        //System.out.println(pinkFloyd);
        //System.out.println(customer);

        List<Artist> artist = artistRepository.findAll();

        for (Artist a : artist) {
            System.out.println(a);
        }
   
    }

}
