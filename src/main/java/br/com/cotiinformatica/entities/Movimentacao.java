package br.com.cotiinformatica.entities;

import br.com.cotiinformatica.enums.TipoMovimentacao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Setter
@Getter
@Entity //mapeando a entidade no banco de dados
@Table(name = "movimentacao") //nome da tabela no banco
public class Movimentacao {

    @Id //chave primária
    @GeneratedValue(strategy = GenerationType.UUID) //gerando o id da entidade
    @Column(name = "id") //nome da coluna na tabela
    private UUID id;

    @Column(name = "nome", length = 100, nullable = false) //campo da tabela
    private String nome;

    @Temporal(TemporalType.DATE) //gravar comente data no banco
    @Column(name = "data", nullable = false) //campo da tabela
    private LocalDate data;

    //precision -> tamanho do campo, scale -> numero de casas decimais
    @Column(name = "valor", precision = 10, scale = 2, nullable = false) //campo da tabela
    private BigDecimal valor;

    @Enumerated(EnumType.STRING) //gravar o nome de cada opção do enum
    @Column(name = "tipo", nullable = false) //campo da tabela
    private TipoMovimentacao tipo;

    //Muitos para 1 (muitas movimentações para 1 categoria)
    @ManyToOne //Cardinalidade do relacionamento
    @JoinColumn(name = "categoria_id", nullable = false) //campo chave estrangeira na tabela
    private Categoria categoria;
}
