interface ReprodutorMusical { void tocar(); }
interface AparelhoTelefonico { void ligar(String numero); }
interface NavegadorInternet { void exibirPagina(String url); }
public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {
    public void tocar() { System.out.println("Tocando música"); }
    public void ligar(String numero) { System.out.println("Ligando para " + numero); }
    public void exibirPagina(String url) { System.out.println("Abrindo " + url); }
    public static void main(String[] args) { Iphone iphone = new Iphone(); iphone.tocar(); iphone.ligar("81999990000"); iphone.exibirPagina("https://dio.me"); }
}
