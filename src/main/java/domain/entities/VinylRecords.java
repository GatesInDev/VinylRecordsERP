package domain.entities;

import java.util.UUID;
import domain.enums.Genre;
import java.time.Year;

public class VinylRecords {

    //#region Private Fields

    private UUID id;
    private String title;
    private Year releaseDate;
    private Genre genre;
    private double price;
    private int stockQuantity;
    private Artist artist;

    //#endregion

    //#region Constructors

    private VinylRecords(String title, Year releaseDate, Genre genre, double price, int stockQuantity, Artist artist) {
        this.id = UUID.randomUUID();
        this.title = title;
        this.releaseDate = releaseDate;
        this.genre = genre;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.artist = artist;
    }

    //#endregion

    //#region Getters

    public UUID getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public Year getReleaseDate() {
        return releaseDate;
    }
    public Genre getGenre() {
        return genre;
    }
    public double getPrice() {
        return price;
    }
    public int getStockQuantity() {
        return stockQuantity;
    }
    public Artist getArtist() {
        return artist;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new VinylRecords instance with validation.
    /// </summary>
    /// <param name="title">The title of the vinyl record.</param>
    /// <param name="releaseDate">The release date of the vinyl record.</param>
    /// <param name="genre">The genre of the vinyl record.</param>
    /// <param name="price">The price of the vinyl record.</param>
    /// <param name="stockQuantity">The stock quantity of the vinyl record.</param>
    /// <param name="artist">The artist associated with the vinyl record.</param>
    /// <returns>A new instance of VinylRecords.</returns>
    /// <exception cref="IllegalArgumentException">Thrown when any validation fails.</exception>
    /// <remarks>This method ensures that all fields are valid before creating the instance.</remarks>
    /// <example>
    /// <code>
    /// Artist artist = Artist.createArtist("Artist Name", Country.USA);
    /// VinylRecords vinyl = VinylRecords.createVinylRecord("Album Title", Date.valueOf("2023-01-01"), Genre.ROCK, 29.99, 100, artist);
    /// </code>
    /// </example>
    /// <seealso cref="Artist"/>
    /// <seealso cref="Genre"/>
    public static VinylRecords createVinylRecord(String title, Year releaseDate, Genre genre, double price, int stockQuantity, Artist artist) {
        
        if (title == null || title.isEmpty()) 
            throw new IllegalArgumentException("Titulo nao pode ser nulo ou vazio.");
        
        if (releaseDate == null) 
            throw new IllegalArgumentException("Data de lancamento nao pode ser nula.");
        
        if (genre == null) 
            throw new IllegalArgumentException("Genero nao pode ser nulo.");
        
        if (price < 0) 
            throw new IllegalArgumentException("Preco nao pode ser negativo.");
        
        if (stockQuantity < 0) 
            throw new IllegalArgumentException("Quantidade em estoque nao pode ser negativa.");
        
        if (artist == null) 
            throw new IllegalArgumentException("Artista nao pode ser nulo.");
        
        return new VinylRecords(title, releaseDate, genre, price, stockQuantity, artist);
    }

    /// <summary>
    /// Method to update the details of an existing VinylRecords instance with validation.
    /// </summary>
    /// <param name="title">The new title of the vinyl record.</param>
    /// <param name="releaseDate">The new release date of the vinyl record.</param>
    /// <param name="genre">The new genre of the vinyl record.</param>
    /// <param name="price">The new price of the vinyl record.</param>
    /// <param name="stockQuantity">The new stock quantity of the vinyl record.</param
    /// <param name="artist">The new artist associated with the vinyl record.</param>
    public void updateVinylRecords(String title, Year releaseDate, Genre genre, double price, int stockQuantity, Artist artist) {
        
        if (title == null || title.isEmpty())
            throw new IllegalArgumentException("Titulo nao pode ser nulo ou vazio.");
        
        if (releaseDate == null)
            throw new IllegalArgumentException("Data de lancamento nao pode ser nula.");
        
        if (genre == null) 
            throw new IllegalArgumentException("Genero nao pode ser nulo.");
        
        if (price < 0) 
            throw new IllegalArgumentException("Preco nao pode ser negativo.");
        
        if (stockQuantity < 0) 
            throw new IllegalArgumentException("Quantidade em estoque nao pode ser negativa.");
        
        if (artist == null) 
            throw new IllegalArgumentException("Artista nao pode ser nulo.");
        
        this.title = title;
        this.releaseDate = releaseDate;
        this.genre = genre;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.artist = artist;
    }

    //#endregion

    //#region Overrides

    @Override
    /// <summary>
    /// Provides a string representation of the VinylRecords instance.
    /// </summary>
    /// <returns>A string containing the details of the vinyl record.</returns>
    public String toString() {
        return "VinylRecords [ Id: " + id + ", Title: " + title + ", Release Date: " + releaseDate + ", Genre: " + genre
                + ", Price: " + price + ", Stock Quantity: " + stockQuantity + ", Artist: " + artist + " ]";
    }

    //#endregion
}

