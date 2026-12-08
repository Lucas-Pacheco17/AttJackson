
public abstract class Robo {
    //Encapsulamento
    private  int codigo;
    private  String nome;
    private  int ataque;
    private  int defesa;
    private  int energia;
    private  int win;
    private  int lose;
    private  int empate;
    private int combate;
    private  int ponto;
    
    

    public Robo(int codigo, String nome, int ataque, int defesa, int energia, int win, int lose, int empate, int combate, int ponto){
        
        this.codigo = codigo;
        this.nome = nome;
        this.ataque = ataque;
        this.defesa = defesa;
        this.energia = energia;
        this.win = win;
        this.lose = lose;
        this.empate = empate;
        this.combate = combate;
        this.ponto = ponto;
    }
    
public abstract String tipoBanco();

public void Consultar() {

        System.out.println("Tipo: " + this.getClass().getSimpleName());
        System.out.println("Código: " + (codigo));
        System.out.println("Nome: " + nome);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defesa: " + defesa);
        System.out.println("Energia " + energia);
        System.out.println("Ponto " + ponto);
        System.out.println("Ponto " + combate);
        
    }
//Métodos para utilizar as variaveis privadas
public int codigo(){
    return codigo;
}

public String nome(){
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}

public int ataque(){
    return ataque;
}
public int ataqueBase(){
    return ataque;
}
public int defesa(){
    return defesa;
}
public int defesaBase() {
    return defesa;
}
public int energia(){
    return energia;
}

public int win(){
    return win;
}

public int lose(){
    return lose;
}

public int empate(){
    return empate;
}

public int combate(){
    return combate;
}

public void setCombate(int combate) {
    this.combate = combate;
}

public int ponto(){
    return ponto;
}

//Set para as variaveis em modificação
public void setEnergia(int energia) {
    this.energia = energia;
}

public void setWin(int win) {
    this.win = win;
}

public void setLose(int lose) {
    this.lose = lose;
}

public void setEmpate(int empate) {
    this.empate = empate;
}

public void setPonto(int ponto) {
    this.ponto = ponto;
}

}