package domain.entities;

import java.util.UUID;
import domain.valueObjects.Email;
import domain.valueObjects.PhoneNumber;

public class Customer {
    
    //#region Private Fields

    private UUID id;
    private String name;
    private Email email;
    private PhoneNumber phoneNumber;

    //#endregion

    //#region Constructors

    private Customer(String name, Email email, PhoneNumber phoneNumber) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    //#endregion

    //#region Getters

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Email getEmail() {
        return email;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new Customer
    /// </summary>
    /// <param name="name">Customer name</param>
    /// <param name="email">Customer email</param>
    /// <param name="phoneNumber">Customer phone number</param>
    /// <returns>New Customer</returns>
    /// <exception cref="IllegalArgumentException">Thrown when name, email or phone number are null or empty</exception>
    /// <exception cref="Exception">Thrown when an unexpected error occurs</exception>
    /// <remarks>Id is generated automatically</remarks>
    /// <example>
    /// Customer customer = Customer.createCustomer("John Doe", "jane.d@example.com", "123-456-7890");
    /// </example>
    public static Customer createCustomer(String name, Email email, PhoneNumber phoneNumber) {

        if (name == null || name.isEmpty()) 
            throw new IllegalArgumentException("Nome nao deve ser nulo ou vazio");

        if (email == null || email.toString().isEmpty())
            throw new IllegalArgumentException("Email nao deve ser nulo ou vazio");

        if (phoneNumber == null || phoneNumber.toString().isEmpty())
            throw new IllegalArgumentException("Telefone nao deve ser nulo ou vazio");

        return new Customer(name, email, phoneNumber);
    }

    /// <summary>
    /// Method to update an existing Customer
    /// </summary>
    /// <param name="name">New customer name</param>
    /// param name="email">New customer email</param>
    /// <param name="phoneNumber">New customer phone number</param>
    /// <exception cref="IllegalArgumentException">Thrown when name, email or phone number are null or empty</exception>
    /// <exception cref="Exception">Thrown when an unexpected error occurs</exception>
    /// <example>
    /// customer.updateCustomer("Jane Doe", "jane.d@example.com", "098-765-4321");
    /// </example>
    public void updateCustomer(String name, Email email, PhoneNumber phoneNumber) {

        if (name == null || name.isEmpty()) 
            throw new IllegalArgumentException("Nome nao deve ser nulo ou vazio");

        if (email == null || email.toString().isEmpty())
            throw new IllegalArgumentException("Email nao deve ser nulo ou vazio");

        if (phoneNumber == null || phoneNumber.toString().isEmpty())
            throw new IllegalArgumentException("Telefone nao deve ser nulo ou vazio");

        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    //#endregion

    //#region Overrides

    @Override
    public String toString() {
        return "Customer [id=" + id + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber + "]";
    }

    //#endregion
}
