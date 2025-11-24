package domain.entities;

import domain.exceptions.DomainExceptions;

public class Sale extends EntityBase {

    private Customer customer;
    private VinylRecords vinylRecord;
    private int quantity;
    private double totalPrice;
    

    private Sale(Customer customer, VinylRecords vinylRecord, int quantity, double totalPrice) {
        super();
        this.customer = customer;
        this.vinylRecord = vinylRecord;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        
    }
    public static Sale createSale(
            Customer customer,
            VinylRecords vinylRecord,
            int quantity) {
        if (customer == null) {
            throw new DomainExceptions("Customer cannot be null");
        }
        if (vinylRecord == null) {
            throw new DomainExceptions("VinylRecord cannot be null");
        }
        if (quantity <= 0) {
            throw new DomainExceptions("Quantity must be greater than zero");
        }
        
        Sale sale = new Sale(customer, vinylRecord, quantity, vinylRecord.getPrice() * quantity);
        
        return sale; 
    }
    public Customer getCustomer() {
        return customer;
    }
    public VinylRecords getVinylRecords() {
        return vinylRecord;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    @Override
    public String toString() {
        return "Sale{" + "id=" + getId() + ", customer=" + customer +", vinylRecord=" + vinylRecord +", quantity=" + quantity +", totalPrice=" + totalPrice +'}';
    }



}