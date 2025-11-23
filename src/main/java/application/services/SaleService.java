package application.services;

import domain.entities.Sale;
import domain.repositories.RepositoryInterface;

/**
 * Simple service for Sale entity built on top of ServiceBase.
 * Delegates to the repository for persistence operations.
 */

public class SaleService extends ServiceBase<Sale> {

    public SaleService(RepositoryInterface<Sale> repository) {
        super(repository);
    }

}
