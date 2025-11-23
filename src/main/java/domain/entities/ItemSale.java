package domain.entities;

public class ItemSale extends EntityBase {

    //#region Private Fields

    private String productName;
    private Double unitPrice;
    private Integer stockQuantity;

    //#endregion

    //#region Constructors

    /// <summary>
    /// Private constructor for ItemSale
    /// </summary>
    /// <param name="productName">Product name</param>
    /// <param name="unitPrice">Unit price</param>
    /// <param name="stockQuantity">Quantity in stock</param>
    private ItemSale(String productName, Double unitPrice, Integer stockQuantity) {
        super();
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
    }

    //#endregion

    //#region Getters

    public String getProductName() {
        return productName;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new ItemSale (stock item)
    /// </summary>
    /// <param name="productName">Product name</param>
    /// <param name="unitPrice">Unit price</param>
    /// <param name="stockQuantity">Quantity in stock</param>
    /// <returns>New ItemSale</returns>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// ItemSale item = ItemSale.createItemSale("Vinyl Record", 59.90, 10);
    /// </example>
    public static ItemSale createItemSale(String productName, Double unitPrice, Integer stockQuantity) {
        
        if (productName == null || productName.isEmpty())
            throw new IllegalArgumentException("Product name cannot be null or empty");

        if (unitPrice == null || unitPrice < 0)
            throw new IllegalArgumentException("Unit price cannot be negative");

        if (stockQuantity == null || stockQuantity < 0)
            throw new IllegalArgumentException("Stock quantity cannot be negative");

        return new ItemSale(productName, unitPrice, stockQuantity);
    }

    /// <summary>
    /// Method to update an existing ItemSale
    /// </summary>
    /// <param name="productName">New product name</param>
    /// <param name="unitPrice">New unit price</param>
    /// <param name="stockQuantity">New quantity in stock</param>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// itemSale.updateItemSale("New Name", 69.90, 15);
    /// </example>
    public void updateItemSale(String productName, Double unitPrice, Integer stockQuantity) {
        
        if (productName == null || productName.isEmpty())
            throw new IllegalArgumentException("Product name cannot be null or empty");

        if (unitPrice == null || unitPrice < 0)
            throw new IllegalArgumentException("Unit price cannot be negative");

        if (stockQuantity == null || stockQuantity < 0)
            throw new IllegalArgumentException("Stock quantity cannot be negative");

        this.productName = productName;
        this.unitPrice = unitPrice;
        this.stockQuantity = stockQuantity;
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
        return "ItemSale [ Id: " + id + ", Product: " + productName 
                + ", Unit Price: " + unitPrice + ", Stock: " + stockQuantity + " ]";
    }

    //#endregion
}
