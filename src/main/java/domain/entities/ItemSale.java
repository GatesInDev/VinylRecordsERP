package domain.entities;

public class ItemSale extends EntityBase {

    //#region Private Fields

    private Double valorUnitario;
    private String produtoNome;
    private Integer quantidade;

    //#endregion Private Fields

    
    //#region Constructors

    private ItemSale (Double valorUnitario, String produtoNome, Integer quantidade){
        super();
        this.valorUnitario = valorUnitario;
        this.produtoNome = produtoNome;
        this.quantidade = quantidade;
    }
     //#endregion Constructors


     //#region Factorys
  
     public static ItemSale createSale (Double valorUnitario, String produtoNome, Integer quantidade) {
        if (valorUnitario == null || valorUnitario < 0)
            throw new IllegalArgumentException("Preço unitário não deve ser nulo ou vazio");

        if (produtoNome == null || produtoNome.isEmpty())
            throw new IllegalArgumentException("Nome do produto não deve ser nulo ou vazio");
        
        if (quantidade == null || quantidade < 0)
            throw new  IllegalArgumentException("Quantidade de produtos não deve ser nulo ou vazio");

        return new ItemSale (valorUnitario, produtoNome, quantidade);
     }

    public void updateItemSale (Double valorUnitario, String produtoNome, Integer quantidade){
        if (valorUnitario == null || valorUnitario < 0)
            throw new IllegalArgumentException("Preço unitário não deve ser nulo ou vazio");
        
        if (produtoNome == null || produtoNome.isEmpty())
            throw new IllegalArgumentException ("Nome do produto não deve ser nulo ou vazio");
        
        if (quantidade == null || quantidade < 0)
            throw new IllegalArgumentException ("Quantidade de produtos não deve ser nulo ou vazio");
        
        this.valorUnitario = valorUnitario;
        this.produtoNome = produtoNome;
        this.quantidade = quantidade;
    }
    
     //#endregion


     //#region Getters

    public double getValorUnitario() {
        return valorUnitario;
    }
    public String getProdutoNome() {
        return produtoNome;
    }
    public Integer getQuantidade() {
        return quantidade;
    }
    //#endregion Getters
}
