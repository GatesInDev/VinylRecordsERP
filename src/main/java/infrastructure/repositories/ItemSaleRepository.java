package infrastructure.repositories;

import domain.entities.ItemSale;

public class ItemSaleRepository extends RepositoryBase<ItemSale> {
    
    //#region Constructors

    /// <summary>
    /// Constructor for ItemSaleRepository
    /// </summary>
    public ItemSaleRepository() {
        super(ItemSale.class);
    }

    //#endregion

}
