package my_programs;
public class CWh_14_String_methods {
    public static void main(String[] args){
        String name = "Vineet";
        System.out.println(name);
        int value = name.length();
        System.out.println(value);
        String lstring = name.toLowerCase();
        System.out.println(lstring);
        String ustring = name.toUpperCase();
        System.out.println(ustring);
        name = name.toUpperCase();
        System.out.println(name);

        String nonTrimmed = "      vineet           ";
        System.out.println(nonTrimmed);
        String trimmed = nonTrimmed.trim();
        System.out.println(trimmed);
        System.out.println(name.substring(2));
        System.out.println(name.substring(2, 4));
        System.out .println( name.replace(  'V','P'));
        System.out.println( name.replace("VI","PU"));
        System.out.println(name.startsWith("Vi"));
        System.out.println(name.endsWith("Vi"));
        System.out.println(name.charAt(5));
        System.out.println(name.indexOf("et"));
        String modifiedName = ("Vineeteeteet");
        System.out.println(modifiedName.lastIndexOf("eet",4));
        System.out.println (name.equals("Vineet"));
        System.out.println (name.equalsIgnoreCase("vineet"));

        System.out.println("I am a escape sequence \" double quote");


    }
}