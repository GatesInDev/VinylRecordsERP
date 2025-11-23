package application.services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import domain.entities.Customer;
import domain.entities.ItemSale;
import domain.entities.Sale;
import domain.entities.VinylRecords;
import domain.exceptions.CustomerNotFoundException;
import domain.exceptions.InsufficientStockException;
import domain.exceptions.ItemSaleNotFoundException;
import domain.exceptions.VinylRecordNotFoundException;
import domain.repositories.RepositoryInterface;

/**
 * Application service to orchestrate the sale process.
 * Handles validation, stock verification, stock deduction, and persistence.
 */
public class PerformSaleService {
    
    //#region Private Fields
    
    private final RepositoryInterface<Customer> customerRepository;
    private final RepositoryInterface<ItemSale> itemSaleRepository;
    private final RepositoryInterface<Sale> saleRepository;
    private final RepositoryInterface<VinylRecords> vinylRecordsRepository;
    
    //#endregion
    
    //#region Constructors
    
    /// <summary>
    /// Constructor for PerformSaleService
    /// </summary>
    /// <param name="customerRepository">Customer repository</param>
    /// <param name="itemSaleRepository">ItemSale (stock) repository</param>
    /// <param name="saleRepository">Sale repository</param>
    /// <param name="vinylRecordsRepository">VinylRecords repository</param>
    public PerformSaleService(
            RepositoryInterface<Customer> customerRepository,
            RepositoryInterface<ItemSale> itemSaleRepository,
            RepositoryInterface<Sale> saleRepository,
            RepositoryInterface<VinylRecords> vinylRecordsRepository) {
        this.customerRepository = customerRepository;
        this.itemSaleRepository = itemSaleRepository;
        this.saleRepository = saleRepository;
        this.vinylRecordsRepository = vinylRecordsRepository;
    }
    
    //#endregion
    
    //#region Public Methods
    
    /// <summary>
    /// Finds a sale by its ID
    /// </summary>
    /// <param name="saleId">Sale UUID</param>
    /// <returns>Sale if found, null otherwise</returns>
    /// <exception cref="RuntimeException">Thrown when an error occurs</exception>
    /// <example>
    /// Sale sale = service.findSaleById(saleId);
    /// </example>
    public Sale findSaleById(UUID saleId) throws RuntimeException {
        
        if (saleId == null)
            throw new RuntimeException("Sale ID cannot be null");
        
        return saleRepository.findById(saleId);
    }
    
    /// <summary>
    /// Lists all sales for a specific customer
    /// </summary>
    /// <param name="customerId">Customer UUID</param>
    /// <returns>List of sales for the customer</returns>
    /// <exception cref="RuntimeException">Thrown when validation fails or error occurs</exception>
    /// <example>
    /// List<Sale> sales = service.listSalesByCustomer(customerId);
    /// </example>
    public List<Sale> listSalesByCustomer(UUID customerId) throws CustomerNotFoundException {
        
        if (customerId == null)
            throw new RuntimeException("Customer ID cannot be null");
        
        // Validate customer exists
        validateCustomer(customerId);
        
        // Get all sales and filter by customer
        List<Sale> allSales = saleRepository.findAll();
        List<Sale> customerSales = new ArrayList<>();
        
        for (Sale sale : allSales) {
            if (sale.getCustomerId().equals(customerId)) {
                customerSales.add(sale);
            }
        }
        
        return customerSales;
    }
    
    /// <summary>
    /// Performs a sale transaction
    /// </summary>
    /// <param name="customerId">Customer UUID</param>
    /// <param name="itemsToPurchase">List of items to purchase (ItemSale UUID and quantity)</param>
    /// <returns>The created and persisted Sale</returns>
    /// <exception cref="RuntimeException">Thrown when validation fails or insufficient stock</exception>
    /// <remarks>
    /// Process:
    /// 1. Validate customer exists
    /// 2. Verify stock for each item
    /// 3. Create sale and add items
    /// 4. Deduct stock quantities
    /// 5. Persist sale and updated stock items
    /// </remarks>
    /// <example>
    /// List<PurchaseItem> items = new ArrayList<>();
    /// items.add(new PurchaseItem(itemId1, 2));
    /// items.add(new PurchaseItem(itemId2, 1));
    /// Sale sale = service.performSale(customerId, items);
    /// </example>
    public Sale performSale(UUID customerId, List<PurchaseItem> itemsToPurchase) 
            throws CustomerNotFoundException, ItemSaleNotFoundException, VinylRecordNotFoundException, InsufficientStockException {
        
        // 1. Validate customer
        Customer customer = validateCustomer(customerId);
        
        // 2. Verify stock and fetch items
        List<ItemSale> stockItems = verifyStock(itemsToPurchase);
        
        // 3. Get all vinyl records for price calculation
        List<VinylRecords> allVinylRecords = vinylRecordsRepository.findAll();
        
        // 4. Create sale
        Sale sale = Sale.createSale(customerId);
        
        // 5. Add items to sale
        for (int i = 0; i < itemsToPurchase.size(); i++) {
            PurchaseItem purchaseItem = itemsToPurchase.get(i);
            ItemSale stockItem = stockItems.get(i);
            sale.addItem(stockItem, purchaseItem.getQuantity());
        }
        
        // 6. Calculate total value
        Double totalValue = sale.calculateTotalValue(stockItems, allVinylRecords);
        
        // 7. Deduct stock
        for (int i = 0; i < itemsToPurchase.size(); i++) {
            PurchaseItem purchaseItem = itemsToPurchase.get(i);
            ItemSale stockItem = stockItems.get(i);
            stockItem.deductStock(purchaseItem.getQuantity());
            itemSaleRepository.save(stockItem);
        }
        
        // 8. Persist sale
        saleRepository.save(sale);
        
        System.out.println("Sale completed successfully!");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Total items: " + sale.getPurchasedItems().size());
        System.out.println("Total value: R$ " + String.format("%.2f", totalValue));
        
        return sale;
    }
    
    //#endregion
    
    //#region Private Methods
    
    /// <summary>
    /// Validates if customer exists
    /// </summary>
    private Customer validateCustomer(UUID customerId) throws CustomerNotFoundException {
        
        if (customerId == null)
            throw new IllegalArgumentException("Customer ID cannot be null");
        
        Customer customer = customerRepository.findById(customerId);
        
        if (customer == null)
            throw new CustomerNotFoundException(customerId);
        
        return customer;
    }
    
    /// <summary>
    /// Verifies stock availability for all items
    /// </summary>
    private List<ItemSale> verifyStock(List<PurchaseItem> itemsToPurchase) 
            throws ItemSaleNotFoundException, VinylRecordNotFoundException, InsufficientStockException {
        
        if (itemsToPurchase == null || itemsToPurchase.isEmpty())
            throw new IllegalArgumentException("Items to purchase list cannot be empty");
        
        List<ItemSale> stockItems = new ArrayList<>();
        
        for (PurchaseItem purchaseItem : itemsToPurchase) {
            
            if (purchaseItem.getItemSaleId() == null)
                throw new IllegalArgumentException("Item ID cannot be null");
            
            if (purchaseItem.getQuantity() == null || purchaseItem.getQuantity() <= 0)
                throw new IllegalArgumentException("Quantity must be greater than zero");
            
            ItemSale stockItem = itemSaleRepository.findById(purchaseItem.getItemSaleId());
            
            if (stockItem == null)
                throw new ItemSaleNotFoundException(purchaseItem.getItemSaleId());
            
            // Get vinyl record info for validation message
            VinylRecords vinyl = vinylRecordsRepository.findById(stockItem.getVinylRecordId());
            
            if (vinyl == null)
                throw new VinylRecordNotFoundException(stockItem.getVinylRecordId());
            
            if (stockItem.getStockQuantity() < purchaseItem.getQuantity())
                throw new InsufficientStockException(
                    vinyl.getTitle(),
                    stockItem.getStockQuantity(),
                    purchaseItem.getQuantity()
                );
            
            stockItems.add(stockItem);
        }
        
        return stockItems;
    }
    
    //#endregion
    
    //#region Inner Class
    
    /// <summary>
    /// Represents an item to be purchased
    /// </summary>
    public static class PurchaseItem {
        private final UUID itemSaleId;
        private final Integer quantity;
        
        public PurchaseItem(UUID itemSaleId, Integer quantity) {
            this.itemSaleId = itemSaleId;
            this.quantity = quantity;
        }
        
        public UUID getItemSaleId() {
            return itemSaleId;
        }
        
        public Integer getQuantity() {
            return quantity;
        }
    }
    
    //#endregion
}
