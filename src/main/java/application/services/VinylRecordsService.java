package application.services;

import domain.entities.VinylRecords;
import domain.repositories.RepositoryInterface;

/**
 * Simple service for Vinyls entity built on top of ServiceBase.
 * Delegates to the repository for persistence operations.
 */


public class VinylRecordsService extends ServiceBase<VinylRecords> {

    public VinylRecordsService(RepositoryInterface<VinylRecords> repository) {
        super(repository);
    }

}
