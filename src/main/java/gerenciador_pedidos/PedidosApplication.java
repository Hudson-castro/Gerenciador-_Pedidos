package gerenciador_pedidos;

import gerenciador_pedidos.pricipal.Principal;
import gerenciador_pedidos.repository.IProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PedidosApplication implements CommandLineRunner {

	private final Principal principal;

    public PedidosApplication(Principal principal) {
        this.principal = principal;
    }

    public static void main(String[] args) {
        SpringApplication.run(PedidosApplication.class, args);

    }


	@Override
	public void run(String... args) throws Exception {
		principal.executar();
	}
}
