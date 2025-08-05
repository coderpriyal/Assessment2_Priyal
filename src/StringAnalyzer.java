public class StringAnalyzer {
    void reverseSentence(String sentence)
    {
        StringBuilder sb = new StringBuilder(sentence);
        System.out.println("Original: " + sentence);
        System.out.println("Reversed: " + sb.reverse().toString());
    }

    void compareStrings(String s1, String s2)
    {
        System.out.println("String Comparison: " + s1 + "equals" + s2 + "->" +s1.equals(s2));
        System.out.println("String Comparison: " + s1 + "equals" + s2 + "->" + s1.equals(s1));

    }
}
