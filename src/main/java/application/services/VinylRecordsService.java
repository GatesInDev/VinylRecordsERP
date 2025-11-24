package application.services;

import domain.entities.VinylRecords;
import domain.repositories.RepositoryInterface;


/**
 * Simple service for Vinyls entity built on top of ServiceBase.
 * Delegates to the repository for persistence operations.
 */


public class VinylRecordsService extends ServiceBase<VinylRecords> {


    private ArtistService artistService;
    /// <summary>
    /// Constructor for VinylRecordsManagementService
    /// </summary>
    /// <param name="vinylRecordsRepository">VinylRecords repository</param>
    /// <param name="itemSaleRepository">ItemSale (stock) repository</param>
    public VinylRecordsService(
            RepositoryInterface<VinylRecords> repository, 
            ArtistService artistService) {
            super(repository);
            this.artistService = artistService;
            
    }

    @Override
    public void save(VinylRecords entity) throws RuntimeException {
        var VinylRecordsExistente = findById(entity.getId());
        var artistExistente = artistService.findById(entity.getArtist().getId());
        if (artistExistente == null) {
            throw new RuntimeException("Artista com ID " + entity.getArtist().getId() + " não existe.");
        }
        if (VinylRecordsExistente != null) {
            throw new RuntimeException("Disco de Vinil com ID " + entity.getId() + " já existe.");
        }
        try {
            var Vinyl = VinylRecords.createVinylRecord(entity.getTitle(), entity.getReleaseDate(), entity.getGenre(), entity.getPrice(), entity.getStockQuantity(), entity.getArtist());
            super.save(Vinyl);
        } catch (Exception e) {
            throw e;
        }  
    }


}
