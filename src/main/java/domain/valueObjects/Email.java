package domain.valueObjects;

import domain.exceptions.DomainExceptions;
import java.io.Serializable;

public final class Email implements Serializable {



    //#region Private Fields

    private final String value;

    //#endregion

    //#region Constructors

    private Email(String value) {
        this.value = value;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new Email
    /// </summary>
    /// <param name="value">Email value</param>
    /// <returns>New Email</returns>
    /// <exception cref="IllegalArgumentException">Thrown when value is null or empty or not a valid email format</exception>
    /// <exception cref="Exception">Thrown when an unexpected error occurs</exception>
    /// <remarks>Email format is validated using a simple regex</remarks>
    /// <example>
    /// Email email = Email.createEmail("jane.d@example.com");
    /// </example>
    
    public static Email createEmail(String value) {

        if (value == null || value.isEmpty()) 
            throw new DomainExceptions("Email nao deve ser nulo ou vazio");

        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"; // Feito com AI
        
        if (!value.matches(emailRegex)) 
            throw new DomainExceptions("Formato de email invalido");

        return new Email(value);
    }

    //#endregion

    //#region Overrides

    @Override
    public String toString() {
        return value;
    }

    //#endregion

}