package gerenciador_pedidos.pricipal;

import gerenciador_pedidos.model.Categoria;
import gerenciador_pedidos.model.Pedido;
import gerenciador_pedidos.model.Produto;
import gerenciador_pedidos.repository.ICategoriaRepository;
import gerenciador_pedidos.repository.IPedidoRepository;
import gerenciador_pedidos.repository.IProdutoRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class Principal {

    private final IProdutoRepository produtoRepository;
    private final ICategoriaRepository categoriaRepository;
    private final IPedidoRepository pedidoRepository;

    public Principal(
            IProdutoRepository produtoRepository,
            ICategoriaRepository categoriaRepository,
            IPedidoRepository pedidoRepository
    ) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
        this.pedidoRepository = pedidoRepository;
    }


    public void executar() {

        Produto produto = new Produto("Notebook", 3500.0);

        Categoria categoria = new Categoria(
                1L,
                "Eletrônicos"
        );

        Pedido pedido = new Pedido(
                1L,
                LocalDate.now()
        );


        produtoRepository.save(produto);

        categoriaRepository.save(categoria);

        pedidoRepository.save(pedido);


        System.out.println("Dados salvos!");
    }
}
