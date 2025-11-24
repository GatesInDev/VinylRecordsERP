package presentation.features;

import application.services.*;
import domain.entities.*;
import domain.valueObjects.*;
import infrastructure.repositories.*;
import infrastructure.teclado.Teclado;
import java.time.Year;
import java.util.UUID;


public class menuAtualizar {

    public static void switchAtualizar(String option) {
        ArtistService serviceArtist = new ArtistService(new ArtistRepository());
        CustomerService serviceCustomer = new CustomerService(new CustomerRepository());
        VinylRecordsService serviceVinylRecords = new VinylRecordsService(new VinylRecordsRepository(),serviceArtist);

        switch (option) {
            case "1" :
                Artist auxiliarArtist = serviceArtist.findById(
                UUID.fromString(
                Teclado.readString("Escreva o ID do Artista a ser atualizado:")));

                serviceArtist.delete(auxiliarArtist.getId());
                auxiliarArtist.updateArtist(
                Teclado.readString("Escreva o novo nome do artista:"), 
                Teclado.readString("Escreva o novo país do artista:"));
                
                serviceArtist.save(auxiliarArtist);

                break;
            case "2" :
                Customer auxiliarCustomer = serviceCustomer.findById(
                UUID.fromString(Teclado.readString("Escreva o ID do Cliente a ser atualizado:")));

                serviceCustomer.delete(auxiliarCustomer.getId());
                auxiliarCustomer.updateCustomer(
                Teclado.readString("Escreva o nome do Cliente:"),
                Email.createEmail(Teclado.readString("Escreva o Email do Cliente:")), 
                PhoneNumber.createPhoneNumber(Teclado.readString("Escreva o telefone do Cliente:")));
                
                serviceCustomer.save(auxiliarCustomer);

                break;
            case "3":
                
                VinylRecords auxiliarVinyl = serviceVinylRecords.findById(
                UUID.fromString(Teclado.readString("Escreva o ID do Disco de Vinil a ser atualizado:")));
                serviceVinylRecords.delete(auxiliarVinyl.getId());
                auxiliarVinyl.updateVinylRecords(
                Teclado.readString("Escreva o nome do Disco:"),
                Year.of(Teclado.readInt("Escreva o ano de lançamento do Disco:")),
                Teclado.readString("Escreva o gênero do Disco:"),
                Teclado.readDouble("Escreva o preço do Disco:"),
                Teclado.readInt("Escreva a quantidade em estoque do Disco:"),
                serviceArtist.findById(UUID.fromString(Teclado.readString("Escreva o ID do Artista do Disco:"))));
                serviceVinylRecords.save(auxiliarVinyl);
                break;
            case "4":
                System.out.println("Atualização de vendas não é permitida.");
                break;
            default:
                throw new AssertionError();
        }
    }

}