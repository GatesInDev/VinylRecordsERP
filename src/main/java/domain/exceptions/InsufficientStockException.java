package domain.exceptions;

/**
 * Exception thrown when there is insufficient stock to complete an operation.
 * Typically used in sales operations when requested quantity exceeds available stock.
 */
public class InsufficientStockException extends RuntimeException {
    
    //#region Constructors
    
    /// <summary>
    /// Creates a new InsufficientStockException with detailed information
    /// </summary>
    /// <param name="itemName">Name of the item with insufficient stock</param>
    /// <param name="availableQuantity">Quantity available in stock</param>
    /// <param name="requestedQuantity">Quantity requested</param>
    public InsufficientStockException(String itemName, Integer availableQuantity, Integer requestedQuantity) {
        super("Insufficient stock for item '" + itemName + "'. Available: " + availableQuantity + ", Requested: " + requestedQuantity);
    }
    
    /// <summary>
    /// Creates a new InsufficientStockException with a custom message
    /// </summary>
    /// <param name="message">Custom error message</param>
    public InsufficientStockException(String message) {
        super(message);
    }
    
    //#endregion
}
