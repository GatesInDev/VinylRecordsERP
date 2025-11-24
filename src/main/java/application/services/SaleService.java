package application.services;

import domain.entities.Sale;
import domain.repositories.RepositoryInterface;


public class SaleService extends ServiceBase<Sale> {

    private CustomerService customerService;
    private VinylRecordsService vinylRecordsService;
    /// <summary>
    /// Constructor for VinylRecordsManagementService
    /// </summary>
    /// <param name="vinylRecordsSertvice">VinylRecords service</param>
    /// <param name="customerService">Customer service</param>

    public SaleService(RepositoryInterface<Sale> repository, CustomerService customerService, VinylRecordsService vinylRecordsService) {
        super(repository);
        this.customerService = customerService;
        this.vinylRecordsService = vinylRecordsService;

    }

    @Override
    public void save(Sale entity) throws RuntimeException {
        var saleExistente = findById(entity.getId());
        var customerExistente = customerService.findById(entity.getCustomer().getId());
        var vinylRecordExistente = vinylRecordsService.findById(entity.getVinylRecords().getId());
        
        if (customerExistente == null) {
            throw new RuntimeException("Cliente com ID " + entity.getCustomer().getId() + " não existe.");
        }
        if (vinylRecordExistente == null) {
            throw new RuntimeException("Disco de Vinil com ID " + entity.getVinylRecords().getId() + " não existe.");
        }
        if (saleExistente != null) {
            throw new RuntimeException("Venda com ID " + entity.getId() + " já existe.");
        }
        try {
            var sale = Sale.createSale(entity.getCustomer(), entity.getVinylRecords(), entity.getQuantity());
            super.save(sale);
        } catch (Exception e) {
            throw e;
        }  
    }

}
