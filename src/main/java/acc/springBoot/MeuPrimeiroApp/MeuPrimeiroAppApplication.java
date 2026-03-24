package acc.springBoot.MeuPrimeiroApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class MeuPrimeiroAppApplication {
	
	@RestController
	@RequestMapping("/contatos")
	public class ContatoController {

		@GetMapping
		public String getContatos() {
		    return "GET funcionando";
		}
		@PostMapping
		public String criarContato() {
		    return "POST funcionando";
		}
		@PutMapping
		public String atualizarContato() {
		    return "PUT funcionando";
		}
		@DeleteMapping
		public String deletarContato() {
		    return "DELETE funcionando";
		}
	}

	public static void main(String[] args) {
		SpringApplication.run(MeuPrimeiroAppApplication.class, args);
	}

}
