package presentation.features;

import application.services.*;
import domain.entities.*;
import infrastructure.repositories.*;
import java.util.List;

public class menuListar {

    public static void switchListar(String option) {
        ArtistService serviceArtist = new ArtistService(new ArtistRepository());
        CustomerService serviceCustomer = new CustomerService(new CustomerRepository());
        VinylRecordsService serviceVinylRecords =new VinylRecordsService(new VinylRecordsRepository(), serviceArtist);

        switch (option) {
            case "1":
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
                try {
                    List<Customer> customers = serviceCustomer.findAll();
                    if (customers.isEmpty()) {
                        System.out.println("Nenhum cliente encontrado.");
                    } else {
                        System.out.println("--- Clientes cadastrados ---");
                        for (Customer c : customers) {
                            System.out.println(c);
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("Erro ao listar clientes: " + ex.getMessage());
                }
                break;
            case "3":
                
                try {
                    List<VinylRecords> vinyls = serviceVinylRecords.findAll();
                    if (vinyls.isEmpty()) {
                        System.out.println("Nenhum disco de vinil encontrado.");
                    } else {
                        System.out.println("--- Discos de Vinil cadastrados ---");
                        for (VinylRecords v : vinyls) {
                            System.out.println(v);
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("Erro ao listar discos de vinil: " + ex.getMessage());
                }
                
                break;
            case "4":
                CustomerService serviceCustomerSale = new CustomerService(new CustomerRepository());
                VinylRecordsService serviceVinylRecordsSale = new VinylRecordsService(new VinylRecordsRepository(), serviceArtist);
                SaleService serviceSale = new SaleService(new SaleRepository(), serviceCustomerSale, serviceVinylRecordsSale);
                try {
                    List<Sale> sales = serviceSale.findAll();
                    if (sales.isEmpty()) {
                        System.out.println("Nenhuma venda encontrada.");
                    } else {
                        System.out.println("--- Vendas cadastradas ---");
                        for (Sale s : sales) {
                            System.out.println(s);
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("Erro ao listar vendas: " + ex.getMessage());
                }
                
                break;
            default:
                throw new AssertionError();
        }
    }
}
