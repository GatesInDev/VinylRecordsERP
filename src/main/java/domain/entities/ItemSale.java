package domain.entities;

public class ItemSale extends EntityBase {

    //#region Private Fields

    private String produtoNome;
    private Double valorUnitario;
    private Integer quantidadeEstoque;

    //#endregion

    //#region Constructors

    /// <summary>
    /// Private constructor for ItemSale
    /// </summary>
    /// <param name="produtoNome">Product name</param>
    /// <param name="valorUnitario">Unit price</param>
    /// <param name="quantidadeEstoque">Quantity in stock</param>
    private ItemSale(String produtoNome, Double valorUnitario, Integer quantidadeEstoque) {
        super();
        this.produtoNome = produtoNome;
        this.valorUnitario = valorUnitario;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    //#endregion

    //#region Getters

    public String getProdutoNome() {
        return produtoNome;
    }

    public Double getValorUnitario() {
        return valorUnitario;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new ItemSale (stock item)
    /// </summary>
    /// <param name="produtoNome">Product name</param>
    /// <param name="valorUnitario">Unit price</param>
    /// <param name="quantidadeEstoque">Quantity in stock</param>
    /// <returns>New ItemSale</returns>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// ItemSale item = ItemSale.createItemSale("Disco de Vinil", 59.90, 10);
    /// </example>
    public static ItemSale createItemSale(String produtoNome, Double valorUnitario, Integer quantidadeEstoque) {
        
        if (produtoNome == null || produtoNome.isEmpty())
            throw new IllegalArgumentException("Nome do produto nao deve ser nulo ou vazio");

        if (valorUnitario == null || valorUnitario < 0)
            throw new IllegalArgumentException("Valor unitario nao deve ser negativo");

        if (quantidadeEstoque == null || quantidadeEstoque < 0)
            throw new IllegalArgumentException("Quantidade em estoque nao deve ser negativa");

        return new ItemSale(produtoNome, valorUnitario, quantidadeEstoque);
    }

    /// <summary>
    /// Method to update an existing ItemSale
    /// </summary>
    /// <param name="produtoNome">New product name</param>
    /// <param name="valorUnitario">New unit price</param>
    /// <param name="quantidadeEstoque">New quantity in stock</param>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// itemSale.updateItemSale("Novo Nome", 69.90, 15);
    /// </example>
    public void updateItemSale(String produtoNome, Double valorUnitario, Integer quantidadeEstoque) {
        
        if (produtoNome == null || produtoNome.isEmpty())
            throw new IllegalArgumentException("Nome do produto nao deve ser nulo ou vazio");

        if (valorUnitario == null || valorUnitario < 0)
            throw new IllegalArgumentException("Valor unitario nao deve ser negativo");

        if (quantidadeEstoque == null || quantidadeEstoque < 0)
            throw new IllegalArgumentException("Quantidade em estoque nao deve ser negativa");

        this.produtoNome = produtoNome;
        this.valorUnitario = valorUnitario;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    //#endregion

    //#region Overrides

    @Override
    public String toString() {
        return "ItemSale [ Id: " + id + ", Produto: " + produtoNome 
                + ", Valor Unitario: " + valorUnitario + ", Estoque: " + quantidadeEstoque + " ]";
    }

    //#endregion
}
