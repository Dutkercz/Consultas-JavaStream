package streams;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Produto {

    private String id = UUID.randomUUID().toString();
    private String nomeProduto;
    private TypeProduto typeProduto;
    private Double preco;
    private Integer quantidade;
    private boolean isActive;
    private LocalDate dataCadastro;


    @Override
    public String toString() {
        return "Produto [id=" + id + ", nomeProduto=" + nomeProduto + ", produto=" + typeProduto + ", preco=" + preco
               + ", quantidade=" + quantidade + "]";
    }

}
