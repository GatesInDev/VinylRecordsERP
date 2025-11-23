package domain.exceptions;

import java.util.UUID;

/**
 * Exception thrown when a sale is not found in the system.
 * Typically used when searching for a sale by ID.
 */
public class SaleNotFoundException extends RuntimeException {
    
    //#region Constructors
    
    /// <summary>
    /// Creates a new SaleNotFoundException with the sale ID
    /// </summary>
    /// <param name="saleId">ID of the sale that was not found</param>
    public SaleNotFoundException(UUID saleId) {
        super("Sale not found with ID: " + saleId);
    }
    
    /// <summary>
    /// Creates a new SaleNotFoundException with a custom message
    /// </summary>
    /// <param name="message">Custom error message</param>
    public SaleNotFoundException(String message) {
        super(message);
    }
    
    //#endregion
}
