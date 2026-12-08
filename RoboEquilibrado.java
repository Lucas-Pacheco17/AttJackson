
public class RoboEquilibrado extends Robo {

    public RoboEquilibrado(int codigo, String nome, int ataque, int defesa, int energia, int win, int lose, int empate, int combate, int ponto) {

        super(codigo, nome, ataque, defesa, energia, win, lose, empate, combate, ponto);

    }
    @Override
    public String tipoBanco() {
        return "Equilibrado";
}
}

