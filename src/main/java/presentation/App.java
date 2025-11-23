package presentation;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

import application.services.ArtistService;
import application.services.PerformSaleService;
import application.services.VinylRecordsManagementService;
import application.services.PerformSaleService.PurchaseItem;
import domain.entities.Artist;
import domain.entities.Customer;
import domain.entities.ItemSale;
import domain.entities.Sale;
import domain.entities.VinylRecords;
import domain.enums.Country;
import domain.enums.Genre;
import domain.exceptions.CustomerNotFoundException;
import domain.exceptions.InsufficientStockException;
import domain.exceptions.VinylRecordNotFoundException;
import domain.valueObjects.Email;
import domain.valueObjects.PhoneNumber;
import infrastructure.repositories.ArtistRepository;
import infrastructure.repositories.CustomerRepository;
import infrastructure.repositories.ItemSaleRepository;
import infrastructure.repositories.SaleRepository;
import infrastructure.repositories.VinylRecordsRepository;
import presentation.menu.MenuArtista;
import presentation.menu.MenuCliente;
import presentation.menu.MenuDisco;
import presentation.menu.MenuEstoque;
import presentation.menu.MenuPrincipal;
import utilitarios.Teclado;
import utilitarios.Video;

/**
 * Console application to manage the Vinyl Records ERP system.
 * Follows layer separation practices: presentation -> application -> infrastructure
 */
public class App {

    // Repositories
    private static ArtistRepository artistRepo = new ArtistRepository();
    private static VinylRecordsRepository vinylRepo = new VinylRecordsRepository();
    private static CustomerRepository customerRepo = new CustomerRepository();
    private static ItemSaleRepository stockRepo = new ItemSaleRepository();
    private static SaleRepository saleRepo = new SaleRepository();
    
    // Services
    private static ArtistService artistService = new ArtistService(artistRepo);
    private static VinylRecordsManagementService vinylService = new VinylRecordsManagementService(vinylRepo, stockRepo);
    private static PerformSaleService saleService = new PerformSaleService(customerRepo, stockRepo, saleRepo, vinylRepo);

    public static void iniciar() {
        Video.mensagem("Loading Vinyl Records ERP System...");
        Video.barraProgresso(50, 15);
        Video.cabecalho("Vinyl Records ERP");
    }

    public static void main(String[] args) {
        
        iniciar();
        int opcaoPrincipal;

        do {
            opcaoPrincipal = MenuPrincipal.exibir();

            switch (opcaoPrincipal) {
                case 1 -> gerenciarArtistas();
                case 2 -> gerenciarDiscos();
                case 3 -> gerenciarClientes();
                case 4 -> gerenciarEstoque();
                case 5 -> realizarVenda();
                case 6 -> visualizarVendas();
                case 7 -> Video.mensagemInfo("Exiting system...");
            }
        } while (opcaoPrincipal != 7);

        Video.mensagemOk("Application finished successfully!");
    }
    
    // ========== ARTISTS ==========
    
    private static void gerenciarArtistas() {
        int opcaoArtista;
        do {
            opcaoArtista = MenuArtista.exibir();
            switch (opcaoArtista) {
                case 1 -> cadastrarArtista();
                case 2 -> listarArtistas();
                case 3 -> Video.mensagemInfo("Returning to main menu...");
            }
        } while (opcaoArtista != 3);
    }
    
    private static void cadastrarArtista() {
        try {
            Video.cabecalho("Register Artist");
            
            String name = Teclado.readString("Artist name:");
            
            Country[] countries = Country.values();
            System.out.println("\nAvailable countries:");
            for (int i = 0; i < countries.length; i++) {
                System.out.println(i + " - " + countries[i]);
            }
            
            int idx = Teclado.readInt("Choose country (enter the number):");
            
            if (idx < 0 || idx >= countries.length) {
                Video.mensagemErro("Invalid index. Operation cancelled.");
                Video.pausa();
                return;
            }
            
            Country country = countries[idx];
            Artist artist = Artist.createArtist(name, country);
            artistService.registerArtist(artist);
            
            Video.mensagemOk("Artist registered successfully: " + artist.getName());
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error registering artist: " + e.getMessage());
            Video.pausa();
        }
    }
    
    private static void listarArtistas() {
        try {
            Video.cabecalho("List All Artists");
            
            List<Artist> artists = artistService.listAllArtists();
            if (artists.isEmpty()) {
                Video.mensagemAlerta("No artists found.");
            } else {
                Video.separador();
                for (Artist a : artists) {
                    System.out.println("- " + a.getName() + " (" + a.getCountry() + ")");
                }
                Video.separador();
            }
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error listing artists: " + e.getMessage());
            Video.pausa();
        }
    }
    
    // ========== VINYL RECORDS ==========
    
    private static void gerenciarDiscos() {
        int opcaoDisco;
        do {
            opcaoDisco = MenuDisco.exibir();
            switch (opcaoDisco) {
                case 1 -> cadastrarDisco();
                case 2 -> listarDiscos();
                case 3 -> Video.mensagemInfo("Returning to main menu...");
            }
        } while (opcaoDisco != 3);
    }
    
    private static void cadastrarDisco() {
        try {
            Video.cabecalho("Register Vinyl Record");
            
            // Check if there are artists
            List<Artist> artists = artistService.listAllArtists();
            if (artists.isEmpty()) {
                Video.mensagemAlerta("No artists registered. Please register an artist first.");
                Video.pausa();
                return;
            }
            
            String title = Teclado.readString("Vinyl record title:");
            int year = Teclado.readInt("Release year:");
            
            Genre[] genres = Genre.values();
            System.out.println("\nAvailable genres:");
            for (int i = 0; i < genres.length && i < 10; i++) {
                System.out.println(i + " - " + genres[i]);
            }
            int genreIdx = Teclado.readInt("Choose genre (enter the number):");
            Genre genre = genres[genreIdx];
            
            double price = Teclado.readDouble("Price:");
            
            System.out.println("\nAvailable artists:");
            for (int i = 0; i < artists.size(); i++) {
                System.out.println(i + " - " + artists.get(i).getName());
            }
            int artistIdx = Teclado.readInt("Choose artist (enter the number):");
            Artist artist = artists.get(artistIdx);
            
            VinylRecords vinyl = VinylRecords.createVinylRecord(title, Year.of(year), genre, price, 0, artist);
            vinylService.registerVinylRecord(vinyl);
            
            Video.mensagemOk("Vinyl record registered successfully: " + vinyl.getTitle());
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error registering vinyl record: " + e.getMessage());
            Video.pausa();
        }
    }
    
    private static void listarDiscos() {
        try {
            Video.cabecalho("List All Vinyl Records");
            
            List<VinylRecords> vinyls = vinylService.listAllVinylRecords();
            if (vinyls.isEmpty()) {
                Video.mensagemAlerta("No vinyl records found.");
            } else {
                Video.separador();
                for (VinylRecords v : vinyls) {
                    ItemSale stock = vinylService.findStockByVinylRecordId(v.getId());
                    int stockQty = (stock != null) ? stock.getStockQuantity() : 0;
                    System.out.println("- " + v.getTitle() + " by " + v.getArtist().getName() + 
                                     " - R$ " + v.getPrice() + " (Stock: " + stockQty + ")");
                }
                Video.separador();
            }
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error listing vinyl records: " + e.getMessage());
            Video.pausa();
        }
    }
    
    // ========== CUSTOMERS ==========
    
    private static void gerenciarClientes() {
        int opcaoCliente;
        do {
            opcaoCliente = MenuCliente.exibir();
            switch (opcaoCliente) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 3 -> Video.mensagemInfo("Returning to main menu...");
            }
        } while (opcaoCliente != 3);
    }
    
    private static void cadastrarCliente() {
        try {
            Video.cabecalho("Register Customer");
            
            String name = Teclado.readString("Customer name:");
            String emailStr = Teclado.readString("Email:");
            Email email = Email.createEmail(emailStr);
            
            String phoneStr = Teclado.readString("Phone number (e.g., +5511987654321):");
            PhoneNumber phone = PhoneNumber.createPhoneNumber(phoneStr);
            
            Customer customer = Customer.createCustomer(name, email, phone);
            customerRepo.save(customer);
            
            Video.mensagemOk("Customer registered successfully: " + customer.getName());
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error registering customer: " + e.getMessage());
            Video.pausa();
        }
    }
    
    private static void listarClientes() {
        try {
            Video.cabecalho("List All Customers");
            
            List<Customer> customers = customerRepo.findAll();
            if (customers.isEmpty()) {
                Video.mensagemAlerta("No customers found.");
            } else {
                Video.separador();
                for (Customer c : customers) {
                    System.out.println("- " + c.getName() + " (" + c.getEmail() + ")");
                }
                Video.separador();
            }
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error listing customers: " + e.getMessage());
            Video.pausa();
        }
    }
    
    // ========== STOCK ==========
    
    private static void gerenciarEstoque() {
        int opcaoEstoque;
        do {
            opcaoEstoque = MenuEstoque.exibir();
            switch (opcaoEstoque) {
                case 1 -> adicionarEstoque();
                case 2 -> visualizarEstoque();
                case 3 -> Video.mensagemInfo("Returning to main menu...");
            }
        } while (opcaoEstoque != 3);
    }
    
    private static void adicionarEstoque() {
        try {
            Video.cabecalho("Add Stock");
            
            List<VinylRecords> vinyls = vinylService.listAllVinylRecords();
            if (vinyls.isEmpty()) {
                Video.mensagemAlerta("No vinyl records found. Please register a vinyl record first.");
                Video.pausa();
                return;
            }
            
            System.out.println("Available vinyl records:");
            for (int i = 0; i < vinyls.size(); i++) {
                System.out.println(i + " - " + vinyls.get(i).getTitle());
            }
            
            int idx = Teclado.readInt("Choose vinyl record (enter the number):");
            VinylRecords vinyl = vinyls.get(idx);
            
            int quantity = Teclado.readInt("Quantity to add:");
            
            vinylService.addStock(vinyl.getId(), quantity);
            Video.mensagemOk("Stock added successfully!");
            Video.pausa();
        } catch (VinylRecordNotFoundException e) {
            Video.mensagemErro("Error: " + e.getMessage());
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error adding stock: " + e.getMessage());
            Video.pausa();
        }
    }
    
    private static void visualizarEstoque() {
        try {
            Video.cabecalho("Stock Status");
            
            List<VinylRecords> vinyls = vinylService.listAllVinylRecords();
            if (vinyls.isEmpty()) {
                Video.mensagemAlerta("No vinyl records found.");
            } else {
                Video.separador();
                for (VinylRecords v : vinyls) {
                    ItemSale stock = vinylService.findStockByVinylRecordId(v.getId());
                    int stockQty = (stock != null) ? stock.getStockQuantity() : 0;
                    System.out.println("- " + v.getTitle() + ": " + stockQty + " units");
                }
                Video.separador();
            }
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error viewing stock: " + e.getMessage());
            Video.pausa();
        }
    }
    
    // ========== SALES ==========
    
    private static void realizarVenda() {
        try {
            Video.cabecalho("Perform Sale");
            
            // List customers
            List<Customer> customers = customerRepo.findAll();
            if (customers.isEmpty()) {
                Video.mensagemAlerta("No customers registered. Please register a customer first.");
                Video.pausa();
                return;
            }
            
            System.out.println("Available customers:");
            for (int i = 0; i < customers.size(); i++) {
                System.out.println(i + " - " + customers.get(i).getName());
            }
            
            int custIdx = Teclado.readInt("Choose customer (enter the number):");
            Customer customer = customers.get(custIdx);
            
            // List vinyl records with stock
            List<VinylRecords> vinyls = vinylService.listAllVinylRecords();
            if (vinyls.isEmpty()) {
                Video.mensagemAlerta("No vinyl records available.");
                Video.pausa();
                return;
            }
            
            // Build purchase list
            List<PurchaseItem> itemsToBuy = new ArrayList<>();
            boolean addingItems = true;
            
            while (addingItems) {
                Video.separador();
                System.out.println("Available vinyl records:");
                for (int i = 0; i < vinyls.size(); i++) {
                    ItemSale stock = vinylService.findStockByVinylRecordId(vinyls.get(i).getId());
                    int stockQty = (stock != null) ? stock.getStockQuantity() : 0;
                    System.out.println(i + " - " + vinyls.get(i).getTitle() + 
                                     " (R$ " + vinyls.get(i).getPrice() + ", Stock: " + stockQty + ")");
                }
                Video.separador();
                
                int vinylIdx = Teclado.readInt("Choose vinyl record index (-1 to finish):");
                
                if (vinylIdx == -1) {
                    addingItems = false;
                    continue;
                }
                
                if (vinylIdx < 0 || vinylIdx >= vinyls.size()) {
                    Video.mensagemAlerta("Invalid index.");
                    continue;
                }
                
                VinylRecords vinyl = vinyls.get(vinylIdx);
                ItemSale stock = vinylService.findStockByVinylRecordId(vinyl.getId());
                
                if (stock == null) {
                    Video.mensagemAlerta("This vinyl has no stock.");
                    continue;
                }
                
                int quantity = Teclado.readInt("Quantity:");
                
                itemsToBuy.add(new PurchaseItem(stock.getId(), quantity));
                Video.mensagemOk("Item added to cart.");
            }
            
            if (itemsToBuy.isEmpty()) {
                Video.mensagemAlerta("No items selected. Sale cancelled.");
                Video.pausa();
                return;
            }
            
            // Perform sale
            Sale sale = saleService.performSale(customer.getId(), itemsToBuy);
            Video.mensagemOk("Sale completed successfully! Sale ID: " + sale.getId());
            Video.pausa();
            
        } catch (CustomerNotFoundException e) {
            Video.mensagemErro("Error: " + e.getMessage());
            Video.pausa();
        } catch (InsufficientStockException e) {
            Video.mensagemErro("Error: " + e.getMessage());
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error performing sale: " + e.getMessage());
            Video.pausa();
        }
    }
    
    private static void visualizarVendas() {
        try {
            Video.cabecalho("Sales History");
            
            List<Sale> sales = saleRepo.findAll();
            if (sales.isEmpty()) {
                Video.mensagemAlerta("No sales found.");
            } else {
                Video.separador();
                for (Sale s : sales) {
                    Customer customer = customerRepo.findById(s.getCustomerId());
                    String customerName = (customer != null) ? customer.getName() : "Unknown";
                    System.out.println("Sale ID: " + s.getId() + 
                                     " - Customer: " + customerName + 
                                     " - Items: " + s.getPurchasedItems().size());
                }
                Video.separador();
            }
            Video.pausa();
        } catch (Exception e) {
            Video.mensagemErro("Error viewing sales: " + e.getMessage());
            Video.pausa();
        }
    }
}
