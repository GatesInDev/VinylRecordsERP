package presentation.features;

import application.services.*;
import domain.entities.*;
import infrastructure.repositories.*;
import java.util.List;

public class menuListar {

    public static void switchListar(String option) {
        switch (option) {
            case "1":
                ArtistService serviceArtist = new ArtistService(new ArtistRepository());
                try {
                    List<Artist> artists = serviceArtist.findAll();
                    if (artists.isEmpty()) {
                        System.out.println("Nenhum artista encontrado.");
                    } else {
                        System.out.println("--- Artistas cadastrados ---");
                        for (Artist a : artists) {
                            System.out.println(a);
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("Erro ao listar artistas: " + ex.getMessage());
                }
                break;
            case "2":
                CustomerService serviceCustomer = new CustomerService(new CustomerRepository());
                try {
                    List<Customer> customers = serviceCustomer.findAll();
                    if (customers.isEmpty()) {
                        System.out.println("Nenhum artista encontrado.");
                    } else {
                        System.out.println("--- Artistas cadastrados ---");
                        for (Customer c : customers) {
                            System.out.println(c);
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("Erro ao listar artistas: " + ex.getMessage());
                }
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
