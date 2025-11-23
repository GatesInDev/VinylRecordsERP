package application.services;

import domain.entities.ItemSale;
import domain.repositories.RepositoryInterface;

/**
 * Service for ItemSale entity built on top of ServiceBase.
 * Delegates to the repository for persistence operations.
 */
public class ItemSaleService extends ServiceBase<ItemSale> {

    public ItemSaleService(RepositoryInterface<ItemSale> repository) {
        super(repository);
    }

}
