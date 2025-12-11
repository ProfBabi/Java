// Classe Abstrata (classe pai)
abstract class Conteudo {
    String titulo;

    public Conteudo(String titulo) {
        this.titulo = titulo; 
    }

    // GET e SET do título
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Método abstrato
    public abstract void reproduzir();
}

// Classe Serie (Herança)
class Serie extends Conteudo {
    int temporadas;
    int episodios;

    public Serie(String titulo, int temporadas, int episodios) {
        super(titulo);
        this.temporadas = temporadas;
        this.episodios = episodios;
    }

    // GETs e SETs de temporadas e episódios
    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    @Override
    public void reproduzir() {
        System.out.println("Série: " + titulo + " - " + temporadas +" temporadas - " + episodios + " episódios.");
    }
}

// Classe Principal
public class App {

    public static void main(String[] args) {

        Conteudo[] lista = new Conteudo[3];
        lista[0] = new Serie("Stranger Things", 5, 34);
        lista[1] = new Serie("The Crown", 6, 40);
        lista[2] = new Serie("Breaking Bad", 5, 62);

        // Exibindo catálogo original
        System.out.println("=== Catálogo Original ===");
        for (Conteudo s : lista) {
            s.reproduzir();
        }

        // ATUALIZAÇÃO DE TODAS AS SÉRIES
        System.out.println("\n Atualizando todas as séries do catálogo...");

        for (Conteudo c : lista) {
            // Só atualiza se for série
            if (c instanceof Serie) {
                Serie novo = (Serie) c;

                // Atualizando com SET
                novo.setTemporadas(novo.getTemporadas() + 1);   // adiciona 1 temporada
                novo.setEpisodios(novo.getEpisodios() + 5);     // adiciona 5 episódios
            }
        }

        // Exibindo catálogo atualizado
        System.out.println("\n=== Catálogo Atualizado ===");
        for (Conteudo s : lista) {
            s.reproduzir();
        }
    }
}
