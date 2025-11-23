package presentation.features;

import application.services.ArtistService;
import application.services.CustomerService;
import domain.entities.Artist;
import domain.entities.Customer;
import domain.valueObjects.Email;
import domain.valueObjects.PhoneNumber;
import infrastructure.repositories.ArtistRepository;
import infrastructure.repositories.CustomerRepository;
import infrastructure.teclado.Teclado;
import java.util.UUID;


public class menuAtualizar {

    public static void switchAtualizar(String option) {
        switch (option) {
            case "1" :
                ArtistService serviceArtist = new ArtistService(new ArtistRepository());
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
                CustomerService serviceCustomer = new CustomerService(new CustomerRepository());
                Customer auxiliarCustomer = serviceCustomer.findById(
                UUID.fromString(Teclado.readString("Escreva o ID do Cliente a ser atualizado:")));

                serviceCustomer.delete(auxiliarCustomer.getId());
                auxiliarCustomer.updateCustomer(
                Teclado.readString("Escreva o nome do Artista:"),
                Email.createEmail(Teclado.readString("Escreva o Email do Cliente:")), 
                PhoneNumber.createPhoneNumber(Teclado.readString("Escreva o telefone do Cliente:")));
                
                serviceCustomer.save(auxiliarCustomer);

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