package application.services;

import domain.entities.Customer;
import domain.repositories.RepositoryInterface;

/**
 * Simple service for Customer entity built on top of ServiceBase.
 * Delegates to the repository for persistence operations.
 */

public class CustomerService extends ServiceBase<Customer> {

    public CustomerService(RepositoryInterface<Customer> repository) {
        super(repository);
    }

}
