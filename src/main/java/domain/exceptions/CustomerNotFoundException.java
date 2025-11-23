package domain.exceptions;

import java.util.UUID;

/**
 * Exception thrown when a customer is not found in the system.
 * Typically used when searching for a customer by ID.
 */
public class CustomerNotFoundException extends RuntimeException {
    
    //#region Constructors
    
    /// <summary>
    /// Creates a new CustomerNotFoundException with the customer ID
    /// </summary>
    /// <param name="customerId">ID of the customer that was not found</param>
    public CustomerNotFoundException(UUID customerId) {
        super("Customer not found with ID: " + customerId);
    }
    
    /// <summary>
    /// Creates a new CustomerNotFoundException with a custom message
    /// </summary>
    /// <param name="message">Custom error message</param>
    public CustomerNotFoundException(String message) {
        super(message);
    }
    
    //#endregion
}
