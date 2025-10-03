package morse;

//Nó da árvore Morse.
public class MorseNode {
    public char symbol;
    public MorseNode left;
    public MorseNode right;

    public MorseNode() {
        this('\0');
    }

    public MorseNode(char symbol) {
        this.symbol = symbol;
        this.left = null;
        this.right = null;
    }
}
