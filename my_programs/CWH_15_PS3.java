package my_programs;
public class CWH_15_PS3 {
    public static void main(String[] args) {
//        Question 1
        String name = "ViNeeT";
        name = name.toLowerCase();
        System.out.println(name);

//        Question 2
        String text = "To Lower Case";
        text = text.replace(" ","_");
        System.out.println(text);

//        Question 3
        String letter = "dear <|name|>,thanks a lot";
        letter = letter.replace("<|name|>","Vinnu");
        System.out.println(letter);

//        Question 4
        String mystring = "this string  contains   and triple   spaces";
        System.out.println(mystring.indexOf("  "));
        System.out.println(mystring.indexOf("   "));

//        Question 5
        String Letter2 = "Dear Vineet,\n\t you are a great learner.\nThanks!";
        System.out.println(Letter2);
    }
}
