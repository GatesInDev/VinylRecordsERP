package domain.exceptions;

import java.util.UUID;

/**
 * Exception thrown when a vinyl record is not found in the system.
 * Typically used when searching for a vinyl record by ID.
 */
public class VinylRecordNotFoundException extends Exception {
    
    //#region Constructors
    
    /// <summary>
    /// Creates a new VinylRecordNotFoundException with the vinyl record ID
    /// </summary>
    /// <param name="vinylRecordId">ID of the vinyl record that was not found</param>
    public VinylRecordNotFoundException(UUID vinylRecordId) {
        super((vinylRecordId != null) 
            ? "Vinyl record not found with ID: " + vinylRecordId 
            : "Vinyl record not found in the system.");
    }
    
    /// <summary>
    /// Creates a new VinylRecordNotFoundException with a custom message
    /// </summary>
    /// <param name="message">Custom error message</param>
    public VinylRecordNotFoundException(String message) {
        super((message != null && !message.isBlank()) 
            ? message 
            : "Vinyl record not found in the system.");
    }
    
    //#endregion
}
