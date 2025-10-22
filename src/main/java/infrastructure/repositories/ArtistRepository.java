package infrastructure.repositories;

import domain.entities.Artist;

public class ArtistRepository extends RepositoryBase<Artist> {
    
    //#region Constructors

    /// <summary>
    /// Constructor for ArtistRepository
    /// </summary>
    public ArtistRepository() {
        super(Artist.class);
    }

    //#endregion
}
