package br.com.cardosofiles.programming_logic_algorithms_dicipline;

import java.util.Scanner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import br.com.cardosofiles.programming_logic_algorithms_dicipline.services.Animal;
import br.com.cardosofiles.programming_logic_algorithms_dicipline.services.Pessoa;
import br.com.cardosofiles.programming_logic_algorithms_dicipline.services.PetShop;

@SpringBootApplication
public class ProgrammingLogicAlgorithmsDiciplineApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProgrammingLogicAlgorithmsDiciplineApplication.class, args);

		PetShop petShop = new PetShop("Meu PetShop");
		Scanner scanner = new Scanner(System.in);

		while (true) {
			System.out.println("\n--- Menu PetShop ---");
			System.out.println("1. Cadastrar cliente");
			System.out.println("2. Cadastrar animal para cliente");
			System.out.println("3. Listar clientes e animais");
			System.out.println("4. Realizar banho");
			System.out.println("5. Realizar tosa");
			System.out.println("6. Realizar consulta veterinária");
			System.out.println("0. Sair");
			System.out.print("Escolha uma opção: ");
			int opcao = scanner.nextInt();
			scanner.nextLine(); // Limpa buffer

			if (opcao == 0)
				break;

			switch (opcao) {
				case 1:
					System.out.print("Nome do cliente: ");
					String nomeCliente = scanner.nextLine();
					System.out.print("Telefone do cliente: ");
					String telefone = scanner.nextLine();
					Pessoa pessoa = new Pessoa(nomeCliente, telefone);
					petShop.adicionarCliente(pessoa);
					System.out.println("Cliente cadastrado!");
					break;
				case 2:
					if (petShop.getClientes().isEmpty()) {
						System.out.println("Nenhum cliente cadastrado.");
						break;
					}
					System.out.println("Clientes:");
					for (int i = 0; i < petShop.getClientes().size(); i++) {
						System.out.println(i + " - " + petShop.getClientes().get(i).getNome());
					}
					System.out.print("Escolha o índice do cliente: ");
					int idxCliente = scanner.nextInt();
					scanner.nextLine();
					Pessoa clienteSel = petShop.getClientes().get(idxCliente);

					System.out.print("Nome do animal: ");
					String nomeAnimal = scanner.nextLine();
					System.out.print("Espécie: ");
					String especie = scanner.nextLine();
					System.out.print("Raça: ");
					String raca = scanner.nextLine();
					System.out.print("Idade: ");
					int idade = scanner.nextInt();
					scanner.nextLine();

					Animal animal = new Animal(nomeAnimal, especie, raca, idade, clienteSel);
					clienteSel.adicionarAnimal(animal);
					System.out.println("Animal cadastrado!");
					break;
				case 3:
					for (Pessoa cli : petShop.getClientes()) {
						System.out.println(
								"Cliente: " + cli.getNome() + " (" + cli.getTelefone() + ")");
						for (Animal ani : cli.getAnimais()) {
							System.out.println("  Animal: " + ani.getNome() + " | Espécie: "
									+ ani.getEspecie() + " | Raça: " + ani.getRaca() + " | Idade: "
									+ ani.getIdade());
						}
					}
					break;
				case 4:
				case 5:
				case 6:
					if (petShop.getClientes().isEmpty()) {
						System.out.println("Nenhum cliente cadastrado.");
						break;
					}
					System.out.println("Clientes:");
					for (int i = 0; i < petShop.getClientes().size(); i++) {
						System.out.println(i + " - " + petShop.getClientes().get(i).getNome());
					}
					System.out.print("Escolha o índice do cliente: ");
					int idxCli = scanner.nextInt();
					scanner.nextLine();
					Pessoa cliSel = petShop.getClientes().get(idxCli);

					if (cliSel.getAnimais().isEmpty()) {
						System.out.println("Este cliente não possui animais.");
						break;
					}
					System.out.println("Animais:");
					for (int i = 0; i < cliSel.getAnimais().size(); i++) {
						System.out.println(i + " - " + cliSel.getAnimais().get(i).getNome());
					}
					System.out.print("Escolha o índice do animal: ");
					int idxAni = scanner.nextInt();
					scanner.nextLine();
					Animal aniSel = cliSel.getAnimais().get(idxAni);

					if (opcao == 4)
						petShop.realizarBanho(aniSel);
					else if (opcao == 5)
						petShop.realizarTosa(aniSel);
					else
						petShop.realizarConsultaVeterinaria(aniSel);
					break;
				default:
					System.out.println("Opção inválida.");
			}
		}
		scanner.close();
		System.out.println("Programa encerrado.");
	}
}
