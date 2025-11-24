package infrastructure.repositories;

import domain.entities.Sale;

public class SaleRepository extends RepositoryBase<Sale> {
    
    //#region Constructors

    /// <summary>
    /// Constructor for SaleRepository
    /// </summary>
    public SaleRepository() {
        super(Sale.class);
    }

    //#endregion  
}
