package morse;

// Ponto -> esquerda, Traço -> direita.

public class MorseTree {
    private MorseNode root;

    public MorseTree() {

        root = new MorseNode('\0');
    }

    public MorseNode getRoot() {
        return root;
    }

    public boolean isEmpty() {
        return root == null || (root.symbol == '\0' && root.left == null && root.right == null);
    }


    public boolean insert(char symbol, String morse) {
        if (morse == null) return false;
        return insertRec(root, symbol, morse.trim(), 0);
    }

    private boolean insertRec(MorseNode node, char symbol, String morse, int idx) {
        if (node == null) return false; // não deveria acontecer com nossa raiz sempre inicializada

        if (idx == morse.length()) {
            if (node.symbol != '\0') return false; // ocupado
            node.symbol = symbol;
            return true;
        }

        char c = morse.charAt(idx);
        if (c == '.') {
            if (node.left == null) node.left = new MorseNode('\0');
            return insertRec(node.left, symbol, morse, idx + 1);
        } else if (c == '-') {
            if (node.right == null) node.right = new MorseNode('\0');
            return insertRec(node.right, symbol, morse, idx + 1);
        } else {
            return false; // caractere inválido
        }
    }

    // Codificar caractere
    public String encodeSymbol(char target) {
        StringBuilder path = new StringBuilder();
        if (encodeRec(root, target, path)) return path.toString();
        return null;
    }

    private boolean encodeRec(MorseNode node, char target, StringBuilder path) {
        if (node == null) return false;
        if (node.symbol == target) return true;

        path.append('.');
        if (encodeRec(node.left, target, path)) return true;
        path.deleteCharAt(path.length() - 1);

        path.append('-');
        if (encodeRec(node.right, target, path)) return true;
        path.deleteCharAt(path.length() - 1);

        return false;
    }

    // Decodificar código morse de um símbolo para caractere
    public char decodeSymbol(String morse) {
        if (morse == null) return '\0';
        return decodeRec(root, morse.trim(), 0);
    }

    private char decodeRec(MorseNode node, String morse, int idx) {
        if (node == null) return '\0';
        if (idx == morse.length()) return node.symbol;
        char c = morse.charAt(idx);
        if (c == '.') return decodeRec(node.left, morse, idx + 1);
        else if (c == '-') return decodeRec(node.right, morse, idx + 1);
        else return '\0';
    }

    // Codificar palavra
    public String encodeWord(String word) {
        if (word == null) return null;
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (char ch : word.toUpperCase().toCharArray()) {
            if (Character.isWhitespace(ch)) {

                sb.append("   ");
                first = true;
                continue;
            }
            String code = encodeSymbol(ch);
            if (code == null) return null;
            if (!first) sb.append(' ');
            sb.append(code);
            first = false;
        }
        return sb.toString();
    }

    // Decodificar sequência
    public String decodeWord(String morseSequence) {
        if (morseSequence == null) return null;
        StringBuilder sb = new StringBuilder();
        String trimmed = morseSequence.trim();
        if (trimmed.isEmpty()) return null;


        String[] tokens = morseSequence.split(" ");
        boolean lastWasSpace = false;
        for (String t : tokens) {
            if (t.isEmpty()) {

                if (!lastWasSpace) {
                    sb.append(' ');
                    lastWasSpace = true;
                }
                continue;
            }
            lastWasSpace = false;
            char c = decodeSymbol(t);
            if (c == '\0') return null;
            sb.append(c);
        }
        return sb.toString().trim();
    }


    public void printTree() {
        printRec(root, "");
    }

    private void printRec(MorseNode node, String prefix) {
        if (node == null) return;
        if (node.symbol != '\0') System.out.println(prefix + " -> " + node.symbol);
        printRec(node.left, prefix + ".");
        printRec(node.right, prefix + "-");
    }
}
