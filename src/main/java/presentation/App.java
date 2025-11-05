package presentation;

import java.util.List;
import java.util.Scanner;

import application.services.ArtistService;
import domain.entities.Artist;
import domain.enums.Country;
import infrastructure.repositories.ArtistRepository;

/**
 * Apresentação simples em console (menu) para testar a aplicação
 * Segue práticas de separação de camadas: presentation -> application -> infrastructure
 */
public class App {

    public static void main(String[] args) {

        ArtistRepository repo = new ArtistRepository();
        ArtistService service = new ArtistService(repo);

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            System.out.println("\n=== Vinyl Records ERP - Menu Básico ===");
            System.out.println("1 - Criar Artista");
            System.out.println("2 - Listar Artistas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    try {
                        System.out.print("Nome do artista: ");
                        String name = scanner.nextLine();

                        Country[] countries = Country.values();
                        System.out.println("Escolha o país (digite o número):");
                        for (int i = 0; i < countries.length; i++) {
                            System.out.println(i + " - " + countries[i]);
                        }
                        System.out.print("Índice do país: ");
                        String idxStr = scanner.nextLine();
                        int idx = Integer.parseInt(idxStr);

                        if (idx < 0 || idx >= countries.length) {
                            System.out.println("Índice inválido. Operação cancelada.");
                            break;
                        }

                        Country country = countries[idx];

                        Artist artist = Artist.createArtist(name, country);
                        service.save(artist);

                        System.out.println("Artista criado: " + artist);
                    } catch (Exception ex) {
                        System.out.println("Erro ao criar artista: " + ex.getMessage());
                    }
                    break;

                case "2":
                    try {
                        List<Artist> artists = service.findAll();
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

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
        System.out.println("Aplicação finalizada.");
    }

}
