public class TestaPessoa {
    public static void main(String[] args) {
        // Classe objeto = new Classe()
        // A linha abaixo cria (instancia) o objeto ze
        Pessoa ze = new Pessoa();
        ze.nome = "Zé da Silva";
        ze.idade = 30;
        ze.imprimirDados();
        //System.out.println(ze.nome);
        //System.out.println(ze.idade);

        // Cria um objeto 'herculano', preenche os atributos
        // e os imprime
        Pessoa herculano = new Pessoa();
        herculano.nome = "Herculano De Biasi";
        herculano.idade = 50;
        herculano.imprimirDados();
    }
}
