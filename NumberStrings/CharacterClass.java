package NumberStrings;

public class CharacterClass {
    public static void main(String[] args) {
        Character ch = Character.valueOf('a');
        System.out.println(Character.isDigit(ch));
        System.out.println(Character.isLetter(ch));
        System.out.println(Character.isWhitespace(ch));
        System.out.println(Character.isLetterOrDigit(ch));
        System.out.println(Character.isUpperCase(ch));
        System.out.println(Character.toUpperCase(ch));
    }
}
