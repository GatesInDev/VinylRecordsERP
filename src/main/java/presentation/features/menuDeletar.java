package presentation.features;

import application.services.*;
import domain.entities.*;
import infrastructure.repositories.*;
import infrastructure.teclado.Teclado;
import java.util.UUID;

public class menuDeletar {
    public static void switchDeletar(String option) {
        ArtistService serviceArtist = new ArtistService(new ArtistRepository());
        CustomerService serviceCustomer = new CustomerService(new CustomerRepository());
        VinylRecordsService serviceVinylRecords = new VinylRecordsService(new VinylRecordsRepository(),serviceArtist);
        

        switch (option) {
            case "1" :
                Artist auxiliarArtist = serviceArtist.findById(UUID.fromString(Teclado.readString("Escreva o ID do Artista a ser deletado:")));
                serviceArtist.delete(auxiliarArtist.getId());

                break;
            case "2" :
                Customer auxiliarCustomer = serviceCustomer.findById(
                UUID.fromString(
                Teclado.readString("Escreva o ID do Cliente a ser deletado:")));
                serviceCustomer.delete(auxiliarCustomer.getId());
                break;
            case "3":
                
                VinylRecords auxiliarVinyl = serviceVinylRecords.findById(
                UUID.fromString(
                Teclado.readString("Escreva o ID do Disco de Vinil a ser deletado:")));
                serviceVinylRecords.delete(auxiliarVinyl.getId());
                break;
            case "4":
                SaleService serviceSale = new SaleService(new SaleRepository(), serviceCustomer, serviceVinylRecords);
                Sale auxiliarSale = serviceSale.findById(
                UUID.fromString(
                Teclado.readString("Escreva o ID da Venda a ser deletada:")));
                serviceSale.delete(auxiliarSale.getId());
                break;
            default:
                throw new AssertionError();
        }
    }
}
