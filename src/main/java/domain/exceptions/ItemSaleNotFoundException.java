package domain.exceptions;

import java.util.UUID;

/**
 * Exception thrown when an item sale is not found in the system.
 * Typically used when searching for an item sale by ID.
 */
public class ItemSaleNotFoundException extends Exception {
    
    //#region Constructors
    
    /// <summary>
    /// Creates a new ItemSaleNotFoundException with the item sale ID
    /// </summary>
    /// <param name="itemSaleId">ID of the item sale that was not found</param>
    public ItemSaleNotFoundException(UUID itemSaleId) {
        super((itemSaleId != null) 
            ? "Item sale not found with ID: " + itemSaleId 
            : "Item sale not found in the system.");
    }
    
    /// <summary>
    /// Creates a new ItemSaleNotFoundException with a custom message
    /// </summary>
    /// <param name="message">Custom error message</param>
    public ItemSaleNotFoundException(String message) {
        super((message != null && !message.isBlank()) 
            ? message 
            : "Item sale not found in the system.");
    }
    
    //#endregion
}
