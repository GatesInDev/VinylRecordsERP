package presentation.features;

import application.services.*;
import domain.entities.*;
import infrastructure.repositories.*;
import infrastructure.teclado.Teclado;
import java.util.UUID;

public class menuDeletar {
    public static void switchDeletar(String option) {
        switch (option) {
            case "1" :
                ArtistService serviceArtist = new ArtistService(new ArtistRepository());
                Artist auxiliarArtist = serviceArtist.findById(UUID.fromString(Teclado.readString("Escreva o ID do Artista a ser deletado:")));
                serviceArtist.delete(auxiliarArtist.getId());

                break;
            case "2" :
                CustomerService serviceCustomer = new CustomerService(new CustomerRepository());
                Customer auxiliarCustomer = serviceCustomer.findById(
                UUID.fromString(
                Teclado.readString("Escreva o ID do Cliente a ser deletado:")));
                serviceCustomer.delete(auxiliarCustomer.getId());
                break;
            case "3":

                break;
            case "4":

                break;
            default:
                throw new AssertionError();
        }
    }
}
