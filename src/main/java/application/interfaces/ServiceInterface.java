package application.interfaces;

import java.util.List;
import java.util.UUID;

public interface ServiceInterface<S> {
    
    void save(S entity) throws RuntimeException;

    S findById(UUID id) throws RuntimeException;

    List<S> findAll() throws RuntimeException;

    void delete(UUID id) throws RuntimeException;
}