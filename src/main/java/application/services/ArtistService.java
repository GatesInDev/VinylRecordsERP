package application.services;

import domain.entities.Artist;
import domain.repositories.RepositoryInterface;

/**
 * Simple service for Artist entity built on top of ServiceBase.
 * Delegates to the repository for persistence operations.
 */
public class ArtistService extends ServiceBase<Artist> {

    public ArtistService(RepositoryInterface<Artist> repository) {
        super(repository);
    }

}
