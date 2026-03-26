import java.util.Arrays;

class Anagram {
    public static void main(String args[]) {
        String s1 = "Listen";
        String s2 = "Silent";
        System.out.println(isAnagram(s1, s2) ? "Anagram" : "Not An Anagram");
    }

    static boolean isAnagram(String s1, String s2) {
        s1 = s1.toUpperCase();
        s2 = s2.toUpperCase();

        if (s1.length() != s2.length())
            return false;

        char c1[] = s1.toCharArray();
        char c2[] = s2.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        return Arrays.equals(c1, c2);
    }
}
