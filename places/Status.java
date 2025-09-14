public class Status {

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        String naming = "Deeleep Gupta";
        System.out.println(naming.charAt(4));
        System.out.println(naming.codePointAt(4));

        String word1 = "Oye Papaji";
        String word2 = "Oye Papaji";
        String word4 = "";
        String word3 = word1 + word2;
        System.out.println(word1.contentEquals(word2));
        System.out.println(word1.concat(word2));
        System.out.println(word4.isEmpty());
        String word6 = word3.replace(word1, "India");
        String word7 = word3.replaceFirst(word1, "china");
        System.out.println(word6);
        System.out.println(word7);


    }
}
