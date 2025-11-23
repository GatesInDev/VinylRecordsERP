package domain.entities;

import java.util.UUID;

public class ItemSale extends EntityBase {

    //#region Private Fields

    private UUID vinylRecordId;
    private Integer stockQuantity;

    //#endregion

    //#region Constructors

    /// <summary>
    /// Private constructor for ItemSale
    /// </summary>
    /// <param name="vinylRecordId">VinylRecord UUID reference</param>
    /// <param name="stockQuantity">Quantity in stock</param>
    private ItemSale(UUID vinylRecordId, Integer stockQuantity) {
        super();
        this.vinylRecordId = vinylRecordId;
        this.stockQuantity = stockQuantity;
    }

    //#endregion

    //#region Getters

    public UUID getVinylRecordId() {
        return vinylRecordId;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new ItemSale (stock item)
    /// </summary>
    /// <param name="vinylRecordId">VinylRecord UUID reference</param>
    /// <param name="stockQuantity">Quantity in stock</param>
    /// <returns>New ItemSale</returns>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// ItemSale item = ItemSale.createItemSale(vinylRecord.getId(), 10);
    /// </example>
    public static ItemSale createItemSale(UUID vinylRecordId, Integer stockQuantity) {
        
        if (vinylRecordId == null)
            throw new IllegalArgumentException("VinylRecord ID cannot be null");

        if (stockQuantity == null || stockQuantity < 0)
            throw new IllegalArgumentException("Stock quantity cannot be negative");

        return new ItemSale(vinylRecordId, stockQuantity);
    }

    /// <summary>
    /// Method to update stock quantity
    /// </summary>
    /// <param name="stockQuantity">New quantity in stock</param>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// itemSale.updateStockQuantity(15);
    /// </example>
    public void updateStockQuantity(Integer stockQuantity) {
        
        if (stockQuantity == null || stockQuantity < 0)
            throw new IllegalArgumentException("Stock quantity cannot be negative");

        this.stockQuantity = stockQuantity;
    }

    /// <summary>
    /// Increases stock quantity by specified amount
    /// </summary>
    /// <param name="quantity">Quantity to add to stock</param>
    /// <exception cref="IllegalArgumentException">Thrown when quantity is invalid</exception>
    /// <example>
    /// itemSale.addStock(5);
    /// </example>
    public void addStock(Integer quantity) {
        
        if (quantity == null || quantity <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero");

        this.stockQuantity += quantity;
    }

    /// <summary>
    /// Decreases stock quantity by specified amount
    /// </summary>
    /// <param name="quantity">Quantity to deduct from stock</param>
    /// <exception cref="IllegalArgumentException">Thrown when quantity is invalid or exceeds stock</exception>
    /// <example>
    /// itemSale.deductStock(2);
    /// </example>
    public void deductStock(Integer quantity) {
        
        if (quantity == null || quantity <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero");

        if (quantity > this.stockQuantity)
            throw new IllegalArgumentException("Requested quantity exceeds available stock");

        this.stockQuantity -= quantity;
    }

    //#endregion

    //#region Overrides

    @Override
    public String toString() {
        return "ItemSale [ Id: " + id + ", VinylRecord ID: " + vinylRecordId 
                + ", Stock: " + stockQuantity + " ]";
    }

    //#endregion
}
