public class RoboDefensivo extends Robo {
    public RoboDefensivo(int codigo, String nome, int ataque, int defesa, int energia, int win, int lose, int empate, int combate, int ponto) {

        super(codigo, nome, ataque, defesa, energia, win, lose, empate, combate, ponto);

    }

//Alterar método da superclasse polimorfismo
    @Override
    public int defesa() {
        return super.defesa() + 3;
    }
    @Override
    public String tipoBanco() {
        return "Defensivo";
}
}
