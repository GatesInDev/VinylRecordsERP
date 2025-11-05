package application.services;

import java.util.List;
import java.util.UUID;

import application.interfaces.*;
import domain.repositories.RepositoryInterface;

public abstract class ServiceBase<S> implements ServiceInterface<S> {
    
    private RepositoryInterface<S> repository;

    public ServiceBase(RepositoryInterface<S> repository) {
        this.repository = repository;
    }
    
    @Override
    public void save(S entity) throws RuntimeException {
        repository.save(entity);
    }

    @Override
    public void delete(UUID id) throws RuntimeException {
        repository.delete(id);
    }   

    @Override
    public S findById(UUID id) throws RuntimeException {
        return repository.findById(id); 
    }

    @Override
    public List<S> findAll() throws RuntimeException {
        return repository.findAll();
    }

}
