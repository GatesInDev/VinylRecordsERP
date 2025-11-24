package presentation.features;


import application.services.*;
import domain.entities.*;
import domain.valueObjects.*;
import infrastructure.repositories.*;
import infrastructure.teclado.Teclado;
import java.time.Year;
import java.util.UUID;


public class menuCriar {

    public static void switchCriar(String option) {
        ArtistService serviceArtist = new ArtistService(new ArtistRepository());
        VinylRecordsService serviceVinylRecords =new VinylRecordsService(new VinylRecordsRepository(),serviceArtist);
        CustomerService serviceCustomer = new CustomerService(new CustomerRepository());
        



        switch (option) {
            case "1" :
                Artist artist = Artist.createArtist(
                Teclado.readString("Escreva o nome do Artista:"), 
                Teclado.readString("Escreva o país do Artista:")
                );
                serviceArtist.save(artist);
                break;
            case "2" :

                Customer customer = Customer.createCustomer(
                Teclado.readString("Escreva o nome do Cliente:"),
                Email.createEmail(Teclado.readString("Escreva o Email do Cliente:")), 
                PhoneNumber.createPhoneNumber(Teclado.readString("Escreva o telefone do Cliente:")));
                serviceCustomer.save(customer);
                break;
            case "3":

               

                VinylRecords vinyl = VinylRecords.createVinylRecord(
                Teclado.readString("Escreva o nome do Disco:"),
                Year.of(Teclado.readInt("Escreva o ano de lançamento do Disco:")),
                Teclado.readString("Escreva o gênero do Disco:"),
                Teclado.readDouble("Escreva o preço do Disco:"),
                Teclado.readInt("Escreva a quantidade em estoque do Disco:"),
                serviceArtist.findById(UUID.fromString(Teclado.readString("Escreva o ID do Artista do Disco:"))));
                serviceVinylRecords.save(vinyl);
                break;
            case "4":
                SaleService serviceSale = new SaleService(new SaleRepository(), serviceCustomer, serviceVinylRecords);
                Sale sale = Sale.createSale(
                serviceCustomer.findById(UUID.fromString(Teclado.readString("Escreva o ID do Cliente:"))),
                serviceVinylRecords.findById(UUID.fromString(Teclado.readString("Escreva o ID do Disco de Vinil:"))),
                Teclado.readInt("Escreva a quantidade vendida:"));
                serviceSale.save(sale);
                break;
            default:
                throw new AssertionError();
        }
    }
}

