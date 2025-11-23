package presentation.features;


import application.services.*;
import domain.entities.*;
import domain.valueObjects.*;
import infrastructure.repositories.*;
import infrastructure.teclado.Teclado;
import java.time.Year;


public class menuCriar {

    public static void switchCriar(String option) {
        switch (option) {
            case "1" :
                ArtistService serviceArtist = new ArtistService(new ArtistRepository());
                Artist artist = Artist.createArtist(
                Teclado.readString("Escreva o nome do Artista:"), 
                Teclado.readString("Escreva o país do Artista:")
                );
                serviceArtist.save(artist);
                break;
            case "2" :
                CustomerService serviceCustomer = new CustomerService(new CustomerRepository());

                Customer customer = Customer.createCustomer(
                Teclado.readString("Escreva o nome do Artista:"),
                Email.createEmail(Teclado.readString("Escreva o Email do Cliente:")), 
                PhoneNumber.createPhoneNumber(Teclado.readString("Escreva o telefone do Cliente:")));
                serviceCustomer.save(customer);
                break;
            case "3":
                VinylRecordsService serviceVinylRecords = new VinylRecordsService(new VinylRecordsRepository());
                
                VinylRecords vinyl = VinylRecords.createVinylRecord(
                Teclado.readString("Escreva o nome do Disco:"),
                Year.of(Teclado.readInt("Escreva o ano de lançamento do Disco:")),
                Teclado.readString("Escreva o gênero do Disco:"),
                Teclado.readDouble("Escreva o preço do Disco:"),
                Teclado.readInt("Escreva a quantidade em estoque do Disco:"),
                Artist.createArtist(Teclado.readString("Escreva o nome do Artista:"), Teclado.readString("Escreva o país do Artista:"))
                );
                serviceVinylRecords.save(vinyl);
                break;
            case "4":

                break;
            default:
                throw new AssertionError();
        }
    }
}

