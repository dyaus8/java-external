public class string {
    public static void main(String[] args) {
        String s = " Aditya Jha ";

        System.out.println("Original: [" + s + "]");
        System.out.println("Trim" + s.trim());
        System.out.println("Upper Case" + s.toUpperCase());
        System.out.println("Lower Case" + s.toLowerCase());
        System.out.println("Index of" + s.indexOf("J"));
        System.out.println("Char At" + s.charAt(7));
        System.out.println("Equals: " + s.trim().equals("Aditya Jha"));
        System.out.println("Replace: " + s.replace("Aditya", "Vagisha"));
        System.out.println("Substring: " + s.substring(4,7));
        System.out.println("Starts With" + s.trim().startsWith("Aditya"));
        System.out.println("Ends With: " + s.trim().endsWith("a"));
        System.out.println("Contains: " + s.contains("Aditya"));

        String s2 = "Good";
        System.out.println(s2.concat(" Morning"));
    }
}
