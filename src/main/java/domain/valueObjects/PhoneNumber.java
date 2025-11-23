package domain.valueObjects;

public final class PhoneNumber {
    
    //#region Private Fields

    private final String value;

    //#endregion

    //#region Constructors

    private PhoneNumber(String value) {
        this.value = value;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new PhoneNumber
    /// </summary>
    /// <param name="value">Phone number value</param>
    /// <returns>New PhoneNumber</returns>
    /// <exception cref="IllegalArgumentException">Thrown when value is null or empty or not a valid phone number format</exception>
    /// <exception cref="Exception">Thrown when an unexpected error occurs</exception>
    /// <remarks>Phone number format is validated using a simple regex</remarks>
    /// <example>
    /// PhoneNumber phoneNumber = PhoneNumber.createPhoneNumber("123-456-7890");
    /// </example>
    
    public static PhoneNumber createPhoneNumber(String value) {

        if (value == null || value.isEmpty()) 
            throw new IllegalArgumentException("Phone number cannot be null or empty");

        String phoneRegex = "^(\\+\\d{1,3}[- ]?)?\\d{10}$"; // Generated with AI
        
        if (!value.matches(phoneRegex)) 
            throw new IllegalArgumentException("Invalid phone number format");

        return new PhoneNumber(value);
    }

    //#endregion

    //#region Overrides

    @Override
    public String toString() {
        return value;
    }

    //#endregion
}
