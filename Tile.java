
public class Tile {

    private char letter;
    private int value;

    public Tile(char letter, int value) {
        
        this.letter = letter;
        this.value = value;
        
    }

    public char getLetter() { 
        return letter; 
    }
    
    public int getValue() { 
        return value;  
    }
    
    public void setLetter(char c) { 
        this.letter = c; 
    }
    
    public void setValue(int v) { 
        this.value  = v; 
    }

    public static void printTile(Tile t) {
        System.out.println(t);  
    }

    @Override
    public String toString() {
        return "Tile[" + letter + ", " + value + "]";
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (!(obj instanceof Tile)) return false;
        
        Tile other = (Tile) obj;
        return this.letter == other.letter && this.value == other.value;
        
    }

    public static void main(String[] args) {
        
        Tile z = new Tile('Z', 10);
        printTile(z); 
        
    }

}
