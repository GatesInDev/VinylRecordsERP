package domain.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Sale extends EntityBase {
    
    //#region Inner Class
    
    /// <summary>
    /// Represents an item purchased in this sale
    /// </summary>
    public static class PurchasedItem implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private final UUID itemSaleId;
        private final Integer quantity;
        
        public PurchasedItem(UUID itemSaleId, Integer quantity) {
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
    
    //#region Private Fields

    private UUID customerId;
    private final List<PurchasedItem> purchasedItems;

    //#endregion

    //#region Constructors

    /// <summary>
    /// Private constructor for Sale
    /// </summary>
    private Sale() {
        super();
        this.purchasedItems = new ArrayList<>();
    }

    //#endregion

    //#region Getters

    /// <summary>
    /// Gets the customer ID for this sale
    /// </summary>
    /// <returns>Customer UUID</returns>
    public UUID getCustomerId() {
        return customerId;
    }

    /// <summary>
    /// Gets the list of purchased items in this sale
    /// </summary>
    /// <returns>Unmodifiable list of purchased items</returns>
    public List<PurchasedItem> getPurchasedItems() {
        return Collections.unmodifiableList(purchasedItems);
    }

    /// <summary>
    /// Calculates the total value of the sale
    /// </summary>
    /// <param name="allStockItems">List of all stock items</param>
    /// <param name="allVinylRecords">List of all vinyl records</param>
    /// <returns>Total value</returns>
    /// <remarks>Requires both lists to calculate based on vinyl record prices</remarks>
    public Double calculateTotalValue(List<ItemSale> allStockItems, List<VinylRecords> allVinylRecords) {
        double total = 0.0;
        for (PurchasedItem purchased : purchasedItems) {
            // Find the stock item
            ItemSale stockItem = null;
            for (ItemSale item : allStockItems) {
                if (item.getId().equals(purchased.getItemSaleId())) {
                    stockItem = item;
                    break;
                }
            }
            
            if (stockItem != null) {
                // Find the vinyl record to get the price
                for (VinylRecords vinyl : allVinylRecords) {
                    if (vinyl.getId().equals(stockItem.getVinylRecordId())) {
                        total += vinyl.getPrice() * purchased.getQuantity();
                        break;
                    }
                }
            }
        }
        return total;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new Sale
    /// </summary>
    /// <param name="customerId">Customer UUID</param>
    /// <returns>New Sale</returns>
    /// <remarks>Sale starts with an empty list of items</remarks>
    /// <example>
    /// Sale sale = Sale.createSale(customer.getId());
    /// </example>
    public static Sale createSale(UUID customerId) {
        
        if (customerId == null)
            throw new IllegalArgumentException("Customer ID cannot be null");
        
        Sale sale = new Sale();
        sale.customerId = customerId;
        return sale;
    }

    /// <summary>
    /// Adds an item from stock to this sale
    /// </summary>
    /// <param name="itemSale">Item from stock</param>
    /// <param name="quantity">Quantity to purchase</param>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// sale.addItem(stockItem, 2);
    /// </example>
    public void addItem(ItemSale itemSale, Integer quantity) {
        
        if (itemSale == null)
            throw new IllegalArgumentException("Item cannot be null");
        
        if (quantity == null || quantity <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero");
        
        if (quantity > itemSale.getStockQuantity())
            throw new IllegalArgumentException("Requested quantity greater than available stock");
        
        this.purchasedItems.add(new PurchasedItem(itemSale.getId(), quantity));
    }

    //#endregion

    //#region Overrides

    @Override
    public String toString() {
        return "Sale [ Id: " + id + ", Total Items: " + purchasedItems.size() + " ]";
    }

    //#endregion
}