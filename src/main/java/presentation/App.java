package presentation;

import java.util.List;
import java.util.Scanner;

import application.services.ArtistService;
import domain.entities.Artist;
import domain.enums.Country;
import infrastructure.repositories.ArtistRepository;

/**
 * Simple console presentation (menu) to test the application
 * Follows layer separation practices: presentation -> application -> infrastructure
 */
public class App {

    public static void main(String[] args) {

        ArtistRepository repo = new ArtistRepository();
        ArtistService service = new ArtistService(repo);

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            System.out.println("\n=== Vinyl Records ERP - Basic Menu ===");
            System.out.println("1 - Create Artist");
            System.out.println("2 - List Artists");
            System.out.println("0 - Exit");
            System.out.print("Choose an option: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    try {
                        System.out.print("Artist name: ");
                        String name = scanner.nextLine();

                        Country[] countries = Country.values();
                        System.out.println("Choose country (enter the number):");
                        for (int i = 0; i < countries.length; i++) {
                            System.out.println(i + " - " + countries[i]);
                        }
                        System.out.print("Country index: ");
                        String idxStr = scanner.nextLine();
                        int idx = Integer.parseInt(idxStr);

                        if (idx < 0 || idx >= countries.length) {
                            System.out.println("Invalid index. Operation cancelled.");
                            break;
                        }

                        Country country = countries[idx];

                        Artist artist = Artist.createArtist(name, country);
                        service.save(artist);

                        System.out.println("Artist created: " + artist);
                    } catch (Exception ex) {
                        System.out.println("Error creating artist: " + ex.getMessage());
                    }
                    break;

                case "2":
                    try {
                        List<Artist> artists = service.findAll();
                        if (artists.isEmpty()) {
                            System.out.println("No artists found.");
                        } else {
                            System.out.println("--- Registered Artists ---");
                            for (Artist a : artists) {
                                System.out.println(a);
                            }
                        }
                    } catch (Exception ex) {
                        System.out.println("Error listing artists: " + ex.getMessage());
                    }
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
        System.out.println("Application finished.");
    }

}
