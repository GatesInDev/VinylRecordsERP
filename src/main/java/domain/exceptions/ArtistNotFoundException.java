package domain.exceptions;

import java.util.UUID;

/**
 * Exception thrown when an artist is not found in the system.
 * Typically used when searching for an artist by ID.
 */
public class ArtistNotFoundException extends Exception {
    
    //#region Constructors
    
    /// <summary>
    /// Creates a new ArtistNotFoundException with the artist ID
    /// </summary>
    /// <param name="artistId">ID of the artist that was not found</param>
    public ArtistNotFoundException(UUID artistId) {
        super((artistId != null) 
            ? "Artist not found with ID: " + artistId 
            : "Artist not found in the system.");
    }
    
    /// <summary>
    /// Creates a new ArtistNotFoundException with a custom message
    /// </summary>
    /// <param name="message">Custom error message</param>
    public ArtistNotFoundException(String message) {
        super((message != null && !message.isBlank()) 
            ? message 
            : "Artist not found in the system.");
    }
    
    //#endregion
}
