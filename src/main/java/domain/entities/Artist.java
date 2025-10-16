package domain.entities;

import java.util.UUID;
import domain.enums.Country;

public class Artist {
    
    //#region Private Fields

    private UUID id;
    private String name;
    private Country country;

    //#endregion

    //#region Constructors

    private Artist(String name, Country country) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.country = country;
    }

    //#endregion

    //#region Getters

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Country getCountry() {
        return country;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new Artist
    /// </summary>
    /// <param name="name">Artist name</param>
    /// <param name="country">Artist country</param>
    /// <returns>New Artist</returns>
    /// <exception cref="IllegalArgumentException">Thrown when name or country are null or empty</exception>
    /// <exception cref="Exception">Thrown when an unexpected error occurs</exception>
    /// <remarks>Id is generated automatically</remarks>
    /// <example>
    /// Artist artist = Artist.createArtist("John Doe", Country.USA);
    /// </example>
    public static Artist createArtist(String name, Country country) {

        if (name == null || name.isEmpty()) 
            throw new IllegalArgumentException("Nome nao deve ser nulo ou vazio");

        if (country == null || country.toString().isEmpty())
            throw new IllegalArgumentException("Pais nao deve ser nulo ou vazio");

        return new Artist(name, country);
    }

    /// <summary>
    /// Method to update an existing Artist
    /// </summary>
    /// <param name="name">New artist name</param>
    /// <param name="country">New artist country</param>
    /// <exception cref="IllegalArgumentException">Thrown when name or country are null or empty</exception>
    /// <exception cref="Exception">Thrown when an unexpected error occurs</exception>
    /// <example>
    /// artist.updateArtist("Jane Doe", Country.CANADA);
    /// </example>
    public void updateArtist(String name, Country country) {

        if (name == null || name.isEmpty()) 
            throw new IllegalArgumentException("Nome nao deve ser nulo ou vazio");

        if (country == null || country.toString().isEmpty())
            throw new IllegalArgumentException("Pais nao deve ser nulo ou vazio");

        this.name = name;
        this.country = country;
    }

    //#endregion

    //#region Overrides

    @Override
    public String toString() {
        return "Artist [ Id: " + id + ", Nome: " + name + ", Pais: " + country + " ]";
    }

    //#endregion
}