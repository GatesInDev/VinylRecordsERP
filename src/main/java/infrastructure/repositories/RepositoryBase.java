package infrastructure.repositories;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import domain.entities.EntityBase;
import domain.repositories.RepositoryInterface;


public abstract class RepositoryBase<R> implements RepositoryInterface<R> {
    
    //#region Private Fields

    private final String filename;

    //#endregion

    //#region Constructors

    /// <summary>
    /// Constructor for RepositoryBase
    /// </summary>
    /// <param name="entity">Entity class type</param>
    /// <remarks>Filename is generated based on entity class name</remarks>
    /// <example>
    /// RepositoryBase<Customer, UUID> customerRepository = new RepositoryBase<>(Customer.class);
    public RepositoryBase(Class<R> classData) {
        try {
            this.filename = classData.getSimpleName() + ".bin";
        }
        catch (Exception e){
            throw new RuntimeException("Error initializing repository: " + e.getMessage());
        }
    }

    //#endregion

    //#region Overrides Methods

    @Override
    public void save(R entity) throws RuntimeException {
        List<R> entities = findAll();

        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(filename))){

            entities.add(entity);
    
            outputStream.writeObject(entities);
        }
        catch (IOException e){
            throw new RuntimeException("Error saving entity to file: " + e.getMessage());
        }
        catch (Exception e){
            throw new RuntimeException("Unexpected error: " + e.getMessage());
        }

    }

    @Override
    public R findById(UUID id) {
        File filePath = new File(filename);

        if (!filePath.exists()) {
            return null;
        }

        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(filePath))){

            List<R> entities = (ArrayList<R>) inputStream.readObject();
            
            for (R entity : entities) {
                if (entity instanceof EntityBase) {
                    EntityBase baseEntity = (EntityBase) entity;
                    if (baseEntity.getId().equals(id)) {
                        return entity;
                    }
                }
            }
        }
        catch (Exception e){
            throw new RuntimeException("Error reading entities from file: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<R> findAll() throws RuntimeException {
        File filePath = new File(filename);

        if (!filePath.exists()) {
            return new ArrayList<R>();
        }

        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(filePath))){

            List<R> entities = (ArrayList<R>) inputStream.readObject();
            
            if (entities == null) {
                entities = new ArrayList<R>();
            }

            return entities;
        }
        catch (Exception e){
            throw new RuntimeException("Error reading entities from file: " + e.getMessage());
        }
    }

    @Override
    public void delete(UUID id) throws RuntimeException {
        File filePath = new File(filename);

        if (!filePath.exists()) {
            throw new RuntimeException("File not found: " + filename);
        }

        try {
            List<R> entities = findAll();
            
            boolean removed = entities.removeIf(entity -> {
                if (entity instanceof EntityBase) {
                    EntityBase baseEntity = (EntityBase) entity;
                    return baseEntity.getId().equals(id);
                }
                return false;
            });

            if (removed) {
                try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(filename))) {
                    outputStream.writeObject(entities);
                }
            }
        }
        catch (Exception e){
            throw new RuntimeException("Error deleting entity: " + e.getMessage());
        }
    }
    

    //#endregion

}
