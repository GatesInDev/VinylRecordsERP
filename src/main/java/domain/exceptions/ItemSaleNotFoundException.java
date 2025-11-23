package domain.exceptions;

import java.util.UUID;

/**
 * Exception thrown when an item sale (stock item) is not found in the system.
 * Typically used when searching for stock by ID.
 */
public class ItemSaleNotFoundException extends RuntimeException {
    
    //#region Constructors
    
    /// <summary>
    /// Creates a new ItemSaleNotFoundException with the item sale ID
    /// </summary>
    /// <param name="itemSaleId">ID of the item sale that was not found</param>
    public ItemSaleNotFoundException(UUID itemSaleId) {
        super("Item sale not found in stock with ID: " + itemSaleId);
    }
    
    /// <summary>
    /// Creates a new ItemSaleNotFoundException with a custom message
    /// </summary>
    /// <param name="message">Custom error message</param>
    public ItemSaleNotFoundException(String message) {
        super(message);
    }
    
    //#endregion
}
