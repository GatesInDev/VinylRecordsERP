package presentation;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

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
import domain.valueObjects.Email;
import domain.valueObjects.PhoneNumber;
import infrastructure.repositories.ArtistRepository;
import infrastructure.repositories.CustomerRepository;
import infrastructure.repositories.ItemSaleRepository;
import infrastructure.repositories.SaleRepository;
import infrastructure.repositories.VinylRecordsRepository;

/**
 * Complete example demonstrating the refactored vinyl records and sales system.
 * Shows:
 * 1. Registering vinyl records in the catalog
 * 2. Adding stock for vinyl records
 * 3. Performing sales
 * 4. Querying sales
 */
public class VinylRecordsSystemExample {

    public static void main(String[] args) {
        
        // Instantiate repositories
        ArtistRepository artistRepo = new ArtistRepository();
        CustomerRepository customerRepo = new CustomerRepository();
        VinylRecordsRepository vinylRepo = new VinylRecordsRepository();
        ItemSaleRepository stockRepo = new ItemSaleRepository();
        SaleRepository saleRepo = new SaleRepository();
        
        // Instantiate services
        VinylRecordsManagementService vinylMgmt = new VinylRecordsManagementService(vinylRepo, stockRepo);
        PerformSaleService saleService = new PerformSaleService(customerRepo, stockRepo, saleRepo, vinylRepo);
        
        try {
            System.out.println("=== STEP 1: Create Artists ===");
            
            Artist pinkFloyd = Artist.createArtist("Pink Floyd", Country.UNITED_KINGDOM);
            Artist beatles = Artist.createArtist("The Beatles", Country.UNITED_KINGDOM);
            Artist ledZeppelin = Artist.createArtist("Led Zeppelin", Country.UNITED_KINGDOM);
            
            artistRepo.save(pinkFloyd);
            artistRepo.save(beatles);
            artistRepo.save(ledZeppelin);
            
            System.out.println("Artists registered: " + pinkFloyd.getName() + ", " 
                + beatles.getName() + ", " + ledZeppelin.getName());
            
            System.out.println("\n=== STEP 2: Register Vinyl Records (Catalog) ===");
            
            VinylRecords vinyl1 = VinylRecords.createVinylRecord(
                "The Dark Side of the Moon", 
                Year.of(1973), 
                Genre.PROGRESSIVE_ROCK, 
                89.90, 
                0, // Stock will be managed separately
                pinkFloyd
            );
            
            VinylRecords vinyl2 = VinylRecords.createVinylRecord(
                "Abbey Road", 
                Year.of(1969), 
                Genre.ROCK, 
                99.90, 
                0,
                beatles
            );
            
            VinylRecords vinyl3 = VinylRecords.createVinylRecord(
                "Led Zeppelin IV", 
                Year.of(1971), 
                Genre.HARD_ROCK, 
                79.90, 
                0,
                ledZeppelin
            );
            
            vinylMgmt.registerVinylRecord(vinyl1);
            vinylMgmt.registerVinylRecord(vinyl2);
            vinylMgmt.registerVinylRecord(vinyl3);
            
            System.out.println("Vinyl records registered in catalog:");
            System.out.println("- " + vinyl1.getTitle() + " by " + vinyl1.getArtist().getName() + " - R$ " + vinyl1.getPrice());
            System.out.println("- " + vinyl2.getTitle() + " by " + vinyl2.getArtist().getName() + " - R$ " + vinyl2.getPrice());
            System.out.println("- " + vinyl3.getTitle() + " by " + vinyl3.getArtist().getName() + " - R$ " + vinyl3.getPrice());
            
            System.out.println("\n=== STEP 3: Add Stock ===");
            
            ItemSale stock1 = vinylMgmt.addStock(vinyl1.getId(), 10);
            ItemSale stock2 = vinylMgmt.addStock(vinyl2.getId(), 5);
            ItemSale stock3 = vinylMgmt.addStock(vinyl3.getId(), 8);
            
            System.out.println("Stock added:");
            System.out.println("- " + vinyl1.getTitle() + ": " + stock1.getStockQuantity() + " units");
            System.out.println("- " + vinyl2.getTitle() + ": " + stock2.getStockQuantity() + " units");
            System.out.println("- " + vinyl3.getTitle() + ": " + stock3.getStockQuantity() + " units");
            
            System.out.println("\n=== STEP 4: Create Customer ===");
            
            Email email = Email.createEmail("john.doe@example.com");
            PhoneNumber phone = PhoneNumber.createPhoneNumber("+5511987654321");
            Customer customer = Customer.createCustomer("John Doe", email, phone);
            customerRepo.save(customer);
            
            System.out.println("Customer created: " + customer.getName());
            
            System.out.println("\n=== STEP 5: Perform Sale ===");
            
            List<PurchaseItem> itemsToBuy = new ArrayList<>();
            itemsToBuy.add(new PurchaseItem(stock1.getId(), 2)); // 2x Pink Floyd
            itemsToBuy.add(new PurchaseItem(stock2.getId(), 1)); // 1x Beatles
            
            Sale sale = saleService.performSale(customer.getId(), itemsToBuy);
            
            System.out.println("\n=== STEP 6: Check Updated Stock ===");
            
            ItemSale stock1Updated = stockRepo.findById(stock1.getId());
            ItemSale stock2Updated = stockRepo.findById(stock2.getId());
            
            System.out.println("Updated stock:");
            System.out.println("- " + vinyl1.getTitle() + ": " + stock1Updated.getStockQuantity() + " units (was 10)");
            System.out.println("- " + vinyl2.getTitle() + ": " + stock2Updated.getStockQuantity() + " units (was 5)");
            
            System.out.println("\n=== STEP 7: Query Sales ===");
            
            Sale foundSale = saleService.findSaleById(sale.getId());
            System.out.println("Found sale: " + foundSale);
            
            List<Sale> customerSales = saleService.listSalesByCustomer(customer.getId());
            System.out.println("Customer has " + customerSales.size() + " sale(s)");
            
            System.out.println("\n=== STEP 8: List All Vinyl Records ===");
            
            List<VinylRecords> allVinyls = vinylMgmt.listAllVinylRecords();
            System.out.println("Total vinyl records in catalog: " + allVinyls.size());
            for (VinylRecords v : allVinyls) {
                ItemSale stock = vinylMgmt.findStockByVinylRecordId(v.getId());
                int stockQty = (stock != null) ? stock.getStockQuantity() : 0;
                System.out.println("- " + v.getTitle() + " (Stock: " + stockQty + ")");
            }
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
