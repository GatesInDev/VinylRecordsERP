package domain.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Sale extends EntityBase {
    
    //#region Inner Class
    
    /// <summary>
    /// Represents an item purchased in this sale
    /// </summary>
    public static class PurchasedItem implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private final UUID itemSaleId;
        private final Integer quantidade;
        
        public PurchasedItem(UUID itemSaleId, Integer quantidade) {
            this.itemSaleId = itemSaleId;
            this.quantidade = quantidade;
        }
        
        public UUID getItemSaleId() {
            return itemSaleId;
        }
        
        public Integer getQuantidade() {
            return quantidade;
        }
    }
    
    //#endregion
    
    //#region Private Fields

    private final List<PurchasedItem> itensComprados;

    //#endregion

    //#region Constructors

    /// <summary>
    /// Private constructor for Sale
    /// </summary>
    private Sale() {
        super();
        this.itensComprados = new ArrayList<>();
    }

    //#endregion

    //#region Getters

    /// <summary>
    /// Gets the list of purchased items in this sale
    /// </summary>
    /// <returns>Unmodifiable list of purchased items</returns>
    public List<PurchasedItem> getItensComprados() {
        return Collections.unmodifiableList(itensComprados);
    }

    /// <summary>
    /// Calculates the total value of the sale
    /// </summary>
    /// <param name="itemSaleRepository">Repository to fetch item prices</param>
    /// <returns>Total value</returns>
    /// <remarks>Requires repository to calculate based on current prices</remarks>
    public Double calcularValorTotal(List<ItemSale> todosItens) {
        double total = 0.0;
        for (PurchasedItem purchased : itensComprados) {
            for (ItemSale item : todosItens) {
                if (item.getId().equals(purchased.getItemSaleId())) {
                    total += item.getValorUnitario() * purchased.getQuantidade();
                    break;
                }
            }
        }
        return total;
    }

    //#endregion

    //#region Factorys

    /// <summary>
    /// Factory method to create a new Sale
    /// </summary>
    /// <returns>New Sale</returns>
    /// <remarks>Sale starts with an empty list of items</remarks>
    /// <example>
    /// Sale sale = Sale.createSale();
    /// </example>
    public static Sale createSale() {
        return new Sale();
    }

    /// <summary>
    /// Adds an item from stock to this sale
    /// </summary>
    /// <param name="itemSale">Item from stock</param>
    /// <param name="quantidade">Quantity to purchase</param>
    /// <exception cref="IllegalArgumentException">Thrown when validation fails</exception>
    /// <example>
    /// sale.adicionarItem(itemDoEstoque, 2);
    /// </example>
    public void adicionarItem(ItemSale itemSale, Integer quantidade) {
        
        if (itemSale == null)
            throw new IllegalArgumentException("Item nao pode ser nulo");
        
        if (quantidade == null || quantidade <= 0)
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        
        if (quantidade > itemSale.getQuantidadeEstoque())
            throw new IllegalArgumentException("Quantidade solicitada maior que estoque disponivel");
        
        this.itensComprados.add(new PurchasedItem(itemSale.getId(), quantidade));
    }

    //#endregion

    //#region Overrides

    @Override
    public String toString() {
        return "Sale [ Id: " + id + ", Total de Itens: " + itensComprados.size() + " ]";
    }

    //#endregion
}