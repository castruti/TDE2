class Node {
    Node[] filhos;
    boolean fimDaPalavra;

    public Node() {
        filhos = new Node[26]; //tamanho maximo pq pode ir de A ate Z
        fimDaPalavra = false;
    }
}

public class TDE2 {
    private Node raiz;

    public TDE2() {
        raiz = new Node();
    }

    // Inserção
    public void inserir(String palavra) {
        Node atual = raiz;
        for (int i = 0; i < palavra.length(); i++) {
            char c = palavra.charAt(i);
            int indice = c - 'a';
            if (atual.filhos[indice] == null) {
                atual.filhos[indice] = new Node();
            }
            atual = atual.filhos[indice];
        }
        atual.fimDaPalavra = true;
    }

    // Busca
    public boolean buscar(String palavra) {
        Node atual = raiz;
        for (int i = 0; i < palavra.length(); i++) {
            char c = palavra.charAt(i);
            int indice = c - 'a';
            if (atual.filhos[indice] == null) {
                return false;
            }
            atual = atual.filhos[indice];
        }
        return atual.fimDaPalavra;
    }

    // Remoção
    public void remover(String palavra) {
        remover(raiz, palavra, 0);
    }

    private boolean remover(Node no, String palavra, int profundidade) {
        if (no == null) return false;

        if (profundidade == palavra.length()) {
            if (!no.fimDaPalavra) return false;
            no.fimDaPalavra = false;
            return semFilhos(no);
        }

        char c = palavra.charAt(profundidade);
        int indice = c - 'a';
        if (remover(no.filhos[indice], palavra, profundidade + 1)) {
            no.filhos[indice] = null;
            return !no.fimDaPalavra && semFilhos(no);
        }

        return false;
    }

    private boolean semFilhos(Node no) {
        for (int i = 0; i < 26; i++) {
            if (no.filhos[i] != null) return false;
        }
        return true;
    }

    // Main
    public static void main(String[] args) {
        TDE2 trie = new TDE2();

        trie.inserir("casa");
        trie.inserir("carro");
        trie.inserir("cao");

        System.out.println("Buscar 'casa': " + trie.buscar("casa"));   // true
        System.out.println("Buscar 'carro': " + trie.buscar("carro")); // true
        System.out.println("Buscar 'casal': " + trie.buscar("casal")); // false

        trie.remover("carro");
        System.out.println("Buscar 'carro' após remoção: " + trie.buscar("carro")); // false
    }
}
