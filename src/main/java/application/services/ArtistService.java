package application.services;

import java.util.List;
import java.util.UUID;

import domain.entities.Artist;
import domain.repositories.RepositoryInterface;

/**
 * Service for Artist entity built on top of ServiceBase.
 * Provides operations to manage artists in the system.
 * Delegates to the repository for persistence operations.
 */
public class ArtistService extends ServiceBase<Artist> {

    //#region Constructors
    
    public ArtistService(RepositoryInterface<Artist> repository) {
        super(repository);
    }
    
    //#endregion
    
    //#region Public Methods
    
    /// <summary>
    /// Registers a new artist in the system
    /// </summary>
    /// <param name="artist">Artist to register</param>
    /// <returns>The registered Artist</returns>
    /// <exception cref="RuntimeException">Thrown when artist is null or error occurs</exception>
    /// <example>
    /// Artist artist = Artist.createArtist("Pink Floyd", Country.UNITED_KINGDOM);
    /// service.registerArtist(artist);
    /// </example>
    public Artist registerArtist(Artist artist) throws RuntimeException {
        
        if (artist == null)
            throw new RuntimeException("Artist cannot be null");
        
        save(artist);
        return artist;
    }
    
    /// <summary>
    /// Finds an artist by its ID
    /// </summary>
    /// <param name="artistId">Artist UUID</param>
    /// <returns>Artist if found, null otherwise</returns>
    /// <exception cref="RuntimeException">Thrown when artistId is null or error occurs</exception>
    /// <example>
    /// Artist artist = service.findArtistById(artistId);
    /// </example>
    public Artist findArtistById(UUID artistId) throws RuntimeException {
        
        if (artistId == null)
            throw new RuntimeException("Artist ID cannot be null");
        
        return findById(artistId);
    }
    
    /// <summary>
    /// Lists all artists in the system
    /// </summary>
    /// <returns>List of all artists</returns>
    /// <exception cref="RuntimeException">Thrown when an error occurs</exception>
    /// <example>
    /// List<Artist> artists = service.listAllArtists();
    /// </example>
    public List<Artist> listAllArtists() throws RuntimeException {
        return findAll();
    }
    
    //#endregion

}
