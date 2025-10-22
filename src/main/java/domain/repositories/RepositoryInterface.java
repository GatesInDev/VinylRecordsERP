package domain.repositories;

import java.util.List;
import java.util.UUID;

public interface RepositoryInterface<R> {
    
    void save(R entity);

    R findById(UUID id);

    List<R> findAll();

    void delete(UUID id);

}
