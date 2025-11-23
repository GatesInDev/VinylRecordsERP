package application.services;

import java.util.List;
import java.util.UUID;

import domain.entities.ItemSale;
import domain.entities.VinylRecords;
import domain.exceptions.VinylRecordNotFoundException;
import domain.repositories.RepositoryInterface;

/**
 * Application service to manage vinyl records catalog and stock.
 * Provides operations to register vinyl records and manage their stock.
 */
public class VinylRecordsManagementService {
    
    //#region Private Fields
    
    private final RepositoryInterface<VinylRecords> vinylRecordsRepository;
    private final RepositoryInterface<ItemSale> itemSaleRepository;
    
    //#endregion
    
    //#region Constructors
    
    /// <summary>
    /// Constructor for VinylRecordsManagementService
    /// </summary>
    /// <param name="vinylRecordsRepository">VinylRecords repository</param>
    /// <param name="itemSaleRepository">ItemSale (stock) repository</param>
    public VinylRecordsManagementService(
            RepositoryInterface<VinylRecords> vinylRecordsRepository,
            RepositoryInterface<ItemSale> itemSaleRepository) {
        this.vinylRecordsRepository = vinylRecordsRepository;
        this.itemSaleRepository = itemSaleRepository;
    }
    
    //#endregion
    
    //#region Public Methods - Vinyl Records Catalog
    
    /// <summary>
    /// Registers a new vinyl record in the catalog
    /// </summary>
    /// <param name="vinylRecord">VinylRecord to register</param>
    /// <returns>The registered VinylRecord</returns>
    /// <exception cref="RuntimeException">Thrown when an error occurs</exception>
    /// <example>
    /// VinylRecords vinyl = VinylRecords.createVinylRecord(...);
    /// service.registerVinylRecord(vinyl);
    /// </example>
    public VinylRecords registerVinylRecord(VinylRecords vinylRecord) throws RuntimeException {
        
        if (vinylRecord == null)
            throw new RuntimeException("VinylRecord cannot be null");
        
        vinylRecordsRepository.save(vinylRecord);
        return vinylRecord;
    }
    
    /// <summary>
    /// Finds a vinyl record by its ID
    /// </summary>
    /// <param name="vinylRecordId">VinylRecord UUID</param>
    /// <returns>VinylRecord if found, null otherwise</returns>
    /// <exception cref="RuntimeException">Thrown when an error occurs</exception>
    /// <example>
    /// VinylRecords vinyl = service.findVinylRecordById(vinylId);
    /// </example>
    public VinylRecords findVinylRecordById(UUID vinylRecordId) throws RuntimeException {
        
        if (vinylRecordId == null)
            throw new RuntimeException("VinylRecord ID cannot be null");
        
        return vinylRecordsRepository.findById(vinylRecordId);
    }
    
    /// <summary>
    /// Lists all vinyl records in the catalog
    /// </summary>
    /// <returns>List of all vinyl records</returns>
    /// <exception cref="RuntimeException">Thrown when an error occurs</exception>
    /// <example>
    /// List<VinylRecords> allVinyls = service.listAllVinylRecords();
    /// </example>
    public List<VinylRecords> listAllVinylRecords() throws RuntimeException {
        return vinylRecordsRepository.findAll();
    }
    
    /// <summary>
    /// Updates an existing vinyl record
    /// </summary>
    /// <param name="vinylRecord">VinylRecord with updated data</param>
    /// <exception cref="VinylRecordNotFoundException">Thrown when vinyl record is not found</exception>
    /// <exception cref="IllegalArgumentException">Thrown when vinylRecord is null</exception>
    /// <example>
    /// vinyl.updateVinylRecords(...);
    /// service.updateVinylRecord(vinyl);
    /// </example>
    public void updateVinylRecord(VinylRecords vinylRecord) throws VinylRecordNotFoundException {
        
        if (vinylRecord == null)
            throw new IllegalArgumentException("VinylRecord cannot be null");
        
        VinylRecords existing = vinylRecordsRepository.findById(vinylRecord.getId());
        if (existing == null)
            throw new VinylRecordNotFoundException(vinylRecord.getId());
        
        vinylRecordsRepository.save(vinylRecord);
    }
    
    //#endregion
    
    //#region Public Methods - Stock Management
    
    /// <summary>
    /// Adds stock for a vinyl record
    /// </summary>
    /// <param name="vinylRecordId">VinylRecord UUID</param>
    /// <param name="quantity">Quantity to add to stock</param>
    /// <returns>The created or updated ItemSale</returns>
    /// <exception cref="VinylRecordNotFoundException">Thrown when vinyl record is not found</exception>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// ItemSale stock = service.addStock(vinylId, 10);
    /// </example>
    public ItemSale addStock(UUID vinylRecordId, Integer quantity) throws VinylRecordNotFoundException {
        
        if (vinylRecordId == null)
            throw new IllegalArgumentException("VinylRecord ID cannot be null");
        
        if (quantity == null || quantity <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero");
        
        // Validate vinyl record exists
        VinylRecords vinyl = vinylRecordsRepository.findById(vinylRecordId);
        if (vinyl == null)
            throw new VinylRecordNotFoundException(vinylRecordId);
        
        // Check if stock already exists for this vinyl
        ItemSale existingStock = findStockByVinylRecordId(vinylRecordId);
        
        if (existingStock != null) {
            // Update existing stock
            existingStock.addStock(quantity);
            itemSaleRepository.save(existingStock);
            return existingStock;
        } else {
            // Create new stock entry
            ItemSale newStock = ItemSale.createItemSale(vinylRecordId, quantity);
            itemSaleRepository.save(newStock);
            return newStock;
        }
    }
    
    /// <summary>
    /// Updates stock quantity for a vinyl record
    /// </summary>
    /// <param name="vinylRecordId">VinylRecord UUID</param>
    /// <param name="newQuantity">New stock quantity</param>
    /// <returns>The updated ItemSale</returns>
    /// <exception cref="ItemSaleNotFoundException">Thrown when stock is not found</exception>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// ItemSale stock = service.updateStock(vinylId, 15);
    /// </example>
    public ItemSale updateStock(UUID vinylRecordId, Integer newQuantity) {
        
        if (vinylRecordId == null)
            throw new IllegalArgumentException("VinylRecord ID cannot be null");
        
        if (newQuantity == null || newQuantity < 0)
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        
        // Find existing stock
        ItemSale stock = findStockByVinylRecordId(vinylRecordId);
        
        if (stock == null)
            throw new RuntimeException("Stock not found for VinylRecord: " + vinylRecordId);
        
        stock.updateStockQuantity(newQuantity);
        itemSaleRepository.save(stock);
        return stock;
    }
    
    /// <summary>
    /// Finds stock by vinyl record ID
    /// </summary>
    /// <param name="vinylRecordId">VinylRecord UUID</param>
    /// <returns>ItemSale if found, null otherwise</returns>
    /// <exception cref="RuntimeException">Thrown when an error occurs</exception>
    /// <example>
    /// ItemSale stock = service.findStockByVinylRecordId(vinylId);
    /// </example>
    public ItemSale findStockByVinylRecordId(UUID vinylRecordId) throws RuntimeException {
        
        if (vinylRecordId == null)
            throw new RuntimeException("VinylRecord ID cannot be null");
        
        List<ItemSale> allStock = itemSaleRepository.findAll();
        
        for (ItemSale stock : allStock) {
            if (stock.getVinylRecordId().equals(vinylRecordId)) {
                return stock;
            }
        }
        
        return null;
    }
    
    //#endregion
}
