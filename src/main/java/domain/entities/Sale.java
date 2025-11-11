package domain.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
  Sale estende EntityBase para ficar compatível com a camada de repositório
  (EntityBase provê id e timestamps usados por RepositoryBase).
*/
public class Sale extends EntityBase {
    private final List<ItemSale> itens;

    public Sale() {
        super();
        this.itens = new ArrayList<>();
    }

    // Se precisar, pode expor o id herdado através de getId() da EntityBase (não re-declare o campo)
    // public UUID getId() { return super.getId(); }


    public List<ItemSale> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public void adicionarItem(ItemSale item) {
        if (item == null) throw new IllegalArgumentException("Item não pode ser nulo");
        this.itens.add(item);
    }

    public Double getValorTotal() {
        double total = 0.0;
        for (ItemSale item : itens) {
            total += item.getValorUnitario() * item.getQuantidade();
        }
        return total;
    }
}