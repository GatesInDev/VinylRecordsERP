package infrastructure.repositories;

import domain.entities.Customer;

public class CustomerRepository extends RepositoryBase<Customer> {
    
    //#region Constructors

    /// <summary>
    /// Constructor for CustomerRepository
    /// </summary>
    public CustomerRepository() {
        super(Customer.class);
    }
    
    //#endregion

}
