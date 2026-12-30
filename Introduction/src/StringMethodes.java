public class StringMethodes {
    public static void main(String[] args){
        String name = "Ayoub ELg";

        int leagth = name.length(); // count nbrs of the index in the value
        char letter = name.charAt(0); // check the value of the index 0 ,1 ,,2 etc...
        int index = name.indexOf("A"); // search for the lettre index
        int lastInex = name.lastIndexOf("E"); // elast index of the value

        name = name.toUpperCase(); // make all maj
        name = name.toLowerCase(); // make all miniscule
        name = name.trim(); // delete eavry space from start and end the vlue
        name = name.replace("E", "e");

        name.isEmpty();
        System.out.println( name.isEmpty());

        
        System.out.println(name.contains(" "));// check if was a space in the value

        System.out.println(name.equals("ali"));// check if the value not the same with the caractres --- use olse equalsIgnoreCase()

        System.out.println(name);

        
    }
}
