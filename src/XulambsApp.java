import java.util.LinkedList;
import java.util.List;

public class XulambsApp {
  private List<Pizza> listaPizzas;

  private int exibirMenu() {
    IO.println("XULAMBS PIZZA");
    IO.println("===================");
    IO.println("1 - Comprar pizza");
    IO.println("2 - Ver todas as compras");
    IO.println("0 - Sair");
    return Integer.parseInt(IO.readln("Digite sua opção: "));
  }

  void comprarPizza() {
    int adicionais = Integer.parseInt(IO.readln("Quantos ingredientes? "));
    Pizza nova = new Pizza(adicionais);
    mostrarNota(nova);
    listaPizzas.add(nova);
  }
  
  void mostrarNota(Pizza pizza) {
    IO.println("Pizza comprada: ");
    IO.println(pizza.gerarCupom());
    IO.println("================");
  }

  void mostrarPizzas() {
    for (int i = 0; i < listaPizzas.size(); i++) {
      for (Pizza pizza : listaPizzas) {
        mostrarNota(pizza);
      }
    }
  }

  private void pausa() {
    IO.println("DIGITE <ENTER> para continuar");
  }

  private void limparTela() {
    IO.println("\033[H\033[23");
  }

  void main() {
    int opcao;
    listaPizzas = new LinkedList<>();
    do {
        opcao = exibirMenu();
        switch (opcao) {
            case 1 -> comprarPizza();
            case 2 -> mostrarPizzas();
            case 0 ->  IO.println("Encerrando");
            default -> IO.println("Opção inválida");
        }
        pausa();
    } while (opcao != 0);
  }   
}
