
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner s = new Scanner(System.in);
        RoboDAO dao = new RoboDAO();
        ArrayList<Robo> robos = dao.listarTodos();

        System.out.println("Digite o número de robôs para participar.");

        int numRobos = s.nextInt();

        Robo robo = null;

        int opt = -1;

        do {

            System.out.println();
            System.out.println("=================================");
            System.out.println("       ==== Gigantes de Aço ====");
            System.out.println("=================================");
            System.out.println("  0. Sair");
            System.out.println("  1. Cadastrar participante");
            System.out.println("  2. Consultar robos");
            System.out.println("  3. Realizar combate");
            System.out.println("  4. Recuperar energia ");
            System.out.println("  5. Excluir robô");
            System.out.println("---------------------------------");
            System.out.println("Digite a operação: ");

            opt = buscarOperacao(s);

            switch (opt) {

                case 0:
                    System.out.println();
                    System.out.println("=================================");
                    System.out.println("          Tchau! Até logo!");
                    System.out.println("=================================");
                    break;

                case 1:

                    System.out.println();
                    System.out.println("=================================");
                    System.out.println("       CADASTRAR Participante");
                    System.out.println("=================================");
                    System.out.println("1 - Robo Ofensivo");
                    System.out.println("2 - Robo Defensivo");
                    System.out.println("3 - Robo Equilibrado");

                    for (int i = 0; i < numRobos; i++) {

                        System.out.println("Código: ");
                        int codigo = s.nextInt();

                        System.out.println("Digite o nome do robo: ");
                        String nome = s.next();

                        System.out.print("Escolha o tipo de robo: ");
                        int opcao = s.nextInt();
                        s.nextLine();
                        int ataque;

                        do {
                            try {
                                System.out.println("Digite o ataque do robo: ");
                                ataque = s.nextInt();

                                if (ataque < 10 && ataque > 30) {
                                    System.out.println("Ataque inválido!");
                                }

                            } catch (InputMismatchException e) {
                                System.out.println("Digite apenas números!");
                                s.next();
                                ataque = 0;
                            }

                        } while (ataque < 10 || ataque > 30);

                        int defesa;

                        do {
                            try {
                                System.out.println("Digite o defesa do robo: ");
                                defesa = s.nextInt();

                                if (defesa < 0 && defesa > 20) {
                                    System.out.println("Defesa inválido!");
                                }

                            } catch (InputMismatchException e) {
                                System.out.println("Digite apenas números!");
                                s.next();
                                defesa = 0;
                            }

                        } while (defesa < 0 || defesa > 20);

                        switch (opcao) {

                            case 1:
                                robo = new RoboOfensivo(
                                        codigo, nome, ataque, defesa,
                                        100, 0, 0, 0, 0, 0);
                                break;

                            case 2:
                                robo = new RoboDefensivo(
                                        codigo, nome, ataque, defesa,
                                        100, 0, 0, 0, 0, 0);
                                break;

                            case 3:
                                robo = new RoboEquilibrado(
                                        codigo, nome, ataque, defesa,
                                        100, 0, 0, 0, 0, 0);
                                break;

                            default:
                                System.out.println("Opção inválida!");
                        }

                        if (robo != null) {

                            if (dao.cadastrar(robo)) {

                                robos.add(robo);

                                System.out.println("Robô cadastrado com sucesso!");

                            } else {

                                System.out.println("Não foi possível cadastrar o robô.");
                            }
                        }

                        System.out.println();
                        System.out.println("---------------------------------");
                        System.out.println("Robô cadastrado com sucesso!");
                        System.out.println("---------------------------------");

                        break;
                    }

                case 2:

                    System.out.println();
                    System.out.println("=================================");
                    System.out.println("         LISTA DOS Robôs");
                    System.out.println("=================================");

                    if (robos.isEmpty()) {
                        System.out.println("Nenhum robô cadastrado.");

                    } else {

                        for (Robo p : robos) {
                            p.Consultar();
                            System.out.println("---------------------------------");
                        }
                    }

                    break;

                case 3:

                    System.out.println();
                    System.out.println("=================================");
                    System.out.println("         Palacio da pancadaria");
                    System.out.println("=================================");
                    System.out.println("Insira o código do primeiro robo: ");

                    int codigo1 = s.nextInt();

                    System.out.println("Insira o código do segundo robo: ");

                    int codigo2 = s.nextInt();

                    Robo robo1 = null;
                    Robo robo2 = null;

                    for (Robo r : robos) {
                        // puxa o método para ter acesso ao valor do código
                        if (r.codigo() == codigo1) {
                            robo1 = r;
                        }

                        if (r.codigo() == codigo2) {
                            robo2 = r;
                        }
                    }

                    if (codigo1 == codigo2) {
                        System.out.println("Robos devem ser diferentes");
                        continue;
                    }

                    if (robo1 == null || robo2 == null) {
                        System.out.println("Código inválido");
                        continue;
                    }

                    Robo primeiro;
                    Robo segundo;
                    // puxa o método para ter acesso ao código
                    if (robo1.ponto() == robo2.ponto()) {

                        primeiro = robo1.codigo() > robo2.codigo() ? robo2 : robo1;
                        segundo = robo1.codigo() > robo2.codigo() ? robo1 : robo2;

                    } else if (robo1.ponto() < robo2.ponto()) {

                        primeiro = robo1;
                        segundo = robo2;

                    } else {

                        primeiro = robo2;
                        segundo = robo1;
                    }

                    for (int i = 1; i <= 5; i++) {

                        System.out.println("Rodada " + i + "ª: ");

                        int dano = primeiro.ataque() - segundo.defesa();

                        if (dano < 0) {
                            dano = 0;

                        } else if (dano < 5) {
                            dano = 5;
                        }

                        if (i % 2 == 0) {
                            dano += 5;
                        }
                        // Usa set para modificar a energia inicial do robô
                        segundo.setEnergia(segundo.energia() - dano);

                        if (segundo.energia() < 0) {
                            segundo.setEnergia(0);
                        }

                        if (segundo.energia() == 0) {
                            break;
                        }

                        primeiro.Consultar();
                        segundo.Consultar();

                        Robo swap = primeiro;
                        primeiro = segundo;
                        segundo = swap;
                    }

                    if (primeiro.energia() == segundo.energia()) {

                        primeiro.setPonto(primeiro.ponto() + 1);
                        segundo.setPonto(segundo.ponto() + 1);

                    } else if (primeiro.energia() > segundo.energia()) {

                        primeiro.setPonto(primeiro.ponto() + 3);
                        primeiro.setWin(primeiro.win() + 1);
                        segundo.setLose(segundo.lose() + 1);

                    } else {

                        segundo.setPonto(segundo.ponto() + 3);
                        segundo.setWin(segundo.win() + 1);
                        primeiro.setLose(primeiro.lose() + 1);
                    }
                    if (dao.atualizarCombate(robo1, robo2)) {

                        System.out.println("Resultado do combate salvo no banco!");

                    } else {

                        System.out.println("Não foi possível salvar o combate.");

                        // Recupera os dados originais do banco
                        robos = dao.listarTodos();
                    }

                    // Incrementa o contador de combates dos participantes
                    robo1.setCombate(robo1.combate() + 1);
                    robo2.setCombate(robo2.combate() + 1);

                    // Salva os resultados no banco de dados
                    if (dao.atualizarCombate(robo1, robo2)) {

                        System.out.println("Combate finalizado e registrado!");

                    } else {

                        System.out.println("Erro ao salvar o resultado do combate.");

                        robos = dao.listarTodos();
                    }
                    break;

                case 4:

                    System.out.println();
                    System.out.println("=================================");
                    System.out.println("         Recuperar energia");
                    System.out.println("=================================");
                    System.out.println("Insira o código do robo a ser recarregado: ");

                    int roboCodigo = s.nextInt();

                    int energiaRecarga = 0;
                    int resto = 0;

                    do {

                        System.out.println("Insira a quantidade de energia a ser recarregada: ");

                        energiaRecarga = s.nextInt();

                        resto = energiaRecarga % 10;

                        if (resto > 0) {
                            System.out.println("Energia informada não é multipla de 10. Digite novamente.");
                        }

                    } while (resto > 0);

                    Robo roboRecarga = null;

                    for (Robo r : robos) {

                        if (r.codigo() == roboCodigo) {
                            roboRecarga = r;
                        }
                    }

                    if (roboRecarga == null) {
                        System.out.println("Robo não encontrado");
                        break;
                    }

                    if ((roboRecarga.energia() + energiaRecarga) > 100) {
                        System.out.println("Operação supera a quantidade de 100 energias. Tente novamente");
                        break;
                    }

                    int pontosAReduzir = energiaRecarga / 10;

                    if (roboRecarga.ponto() < pontosAReduzir) {
                        System.out.println("Robo não possui a quantidade necessária de pontos. Tente novamente");
                        break;
                    }

                    roboRecarga.setEnergia(roboRecarga.energia() + energiaRecarga);
                    roboRecarga.setPonto(roboRecarga.ponto() - pontosAReduzir);
                    if (dao.atualizar(roboRecarga)) {

                        System.out.println("Energia recuperada com sucesso!");

                    } else {

                        roboRecarga.setEnergia(roboRecarga.energia() - energiaRecarga);
                        roboRecarga.setPonto(roboRecarga.ponto() + pontosAReduzir);

                        System.out.println("Erro ao salvar a recuperação no banco.");
                    }
                    break;

                case 5:

                    System.out.println();
                    System.out.println("=================================");
                    System.out.println("         Excluir robos");
                    System.out.println("=================================");
                    System.out.println("Digite o código do robo a ser excluído: ");
                    int codigo = s.nextInt();

                    if (dao.excluir(codigo)) {
                        robos.removeIf(r -> r.codigo() == codigo);
                        System.out.println("Robô excluído com sucesso!");

                    } else {

                        System.out.println("Robô não encontrado ou não foi possível excluir.");
                    }

            }

        } while (opt != 0);

        s.close();
    }

    public static int buscarOperacao(Scanner s) {

        int opt = -1;

        do {

            try {
                opt = s.nextInt();

            } catch (InputMismatchException e) {

                s.next();

                System.out.println();
                System.out.println("=================================");
                System.out.println("         OPERAÇÃO INVÁLIDA");
                System.out.println("=================================");
                System.out.println("Digite novamente a informação!");

                opt = -1;
            }

        } while (opt < 0);

        return opt;
    }
}
