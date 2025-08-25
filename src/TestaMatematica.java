public class TestaMatematica {
    public static void main(String[] args) {
        Matematica mat = new Matematica();
        System.out.println("Soma = " + mat.somar(40, 2));
        System.out.println("Idade = " + mat.subtrair(2025, 1975));

        System.out.println(new Matematica().somar(665, 1));
    }
}
