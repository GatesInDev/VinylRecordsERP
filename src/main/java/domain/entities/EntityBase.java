package domain.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

public abstract class EntityBase implements Serializable {

    //#region Private Fields

    protected UUID id;
    protected Date createdAt;
    protected Date updatedAt;

    //#endregion

    //#region Constructors

    /// <summary>
    /// Default constructor that initializes the entity with a unique ID and timestamps.
    /// </summary>
    /// <remarks>
    /// The ID is generated automatically using UUID.
    /// The createdAt and updatedAt timestamps are set to the current date and time.
    /// </remarks>
    /// <example>
    /// EntityBase entity = new EntityBase();
    /// </example>
    public EntityBase() {
        this.id = UUID.randomUUID();
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    //#endregion

    //#region Getters

    /// <summary>
    /// Gets the unique identifier of the entity.  
    /// </summary>
    /// <returns>The UUID of the entity.</returns>
    public UUID getId() {
        return id;
    }

    /// <summary>
    /// Gets the creation timestamp of the entity.
    /// </summary>
    /// <returns>The Date when the entity was created.</returns>
    public Date getCreatedAt() {
        return createdAt;
    }

    /// <summary>
    /// Gets the last updated timestamp of the entity.
    /// </summary>
    /// <returns>The Date when the entity was last updated.</returns>  
    public Date getUpdatedAt() {
        return updatedAt;
    }

    //#endregion
}
