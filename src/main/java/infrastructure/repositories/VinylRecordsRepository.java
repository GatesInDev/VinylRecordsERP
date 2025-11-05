package infrastructure.repositories;

import domain.entities.VinylRecords;

public class VinylRecordsRepository extends RepositoryBase<VinylRecords> {
    
    //#region Constructors

    /// <summary>
    /// Constructor for VinylRecordsRepository
    /// </summary>
    public VinylRecordsRepository() {
        super(VinylRecords.class);
    }

    //#endregion

}
