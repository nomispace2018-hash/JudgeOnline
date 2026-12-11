package a15_09_convertToUpperCase;
public class ConvertToUpperCase {
    public static void main(String[] args) {
        
        String[] array = {"Iron Man", "Captain America", "Hulk, Spider-Man", "Thor", "Black Widow", "Wolverine", "Deadpool", "Doctor Strange", "Black Panther"};
        
        //Creamos instancia
        ConvertToUpperCase instancia = new ConvertToUpperCase();
        String[] finalArray = instancia.convertToUpperCase(array);
        
        //Imprimimos
        String frase = "";
        for (int i  = 0; i < finalArray.length; i++) {
            if (frase.isEmpty()) {
                frase = finalArray[i] + "";
            } else {
                frase = frase + ", " + finalArray[i];
            }
        }
        
        System.out.print("[");
        System.out.print(frase);
        System.out.print("]");
    }
    
    public String[] convertToUpperCase(String[] array) {
        String[] finalArray = new String[array.length];
        int posicio = 0;
        
        for (String paraula : array) {
            finalArray[posicio] = paraula.toUpperCase();
            posicio++;
        }
        
        return finalArray;
    }
}