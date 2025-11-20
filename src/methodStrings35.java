public class methodStrings35 {
    public static void main(String[] args) {

        String s = "Welcome to MCA";
        String s0 = "This is the 2025-27 batch";
        System.out.println("Length of s = " + s.length());
        System.out.println("Is s empty? = " + s.isEmpty());
        System.out.println("Joining s and s1 "+ String.join("-",s,s0));

        String s1 = "  Dalima  ";
        String ss = "dalima";

        System.out.println("Trimmed s1 = " + s1.trim());
        System.out.println("Is trimmed s1 equal to ss (ignore case)? = " + s1.trim().equalsIgnoreCase(ss));

        System.out.println("s1 in lowercase = " + s1.toLowerCase());
        System.out.println("s1 in uppercase = " + s1.toUpperCase());

        System.out.println("Does s equal s1? = " + s.equals(s1));
        System.out.println("Character at index 5 in s = " + s.charAt(5));
        System.out.println("Substring of s from index 2 to 13 = " + s.substring(2, 13));

        int a = 234;
        String value = String.valueOf(a);
        System.out.println("String value of integer a = " + value);

        System.out.println("Index of 'M' in s = " + s.indexOf("M"));

        String s2 = "Java lab is going";

        System.out.println("s2 starts with \"Java\"? = " + s2.startsWith("Java"));
        System.out.println("s2 ends with \"ing\"? = " + s2.endsWith("ing"));
        System.out.println("s2 starts with \"g\"? = " + s2.startsWith("g"));
        System.out.println("s2 starts with \"J\"? = " + s2.startsWith("J"));
        System.out.println("Does s2 contain \"lab\"? = " + s2.contains("lab"));
        System.out.println("Last index of 'g' in s2 = " + s2.lastIndexOf("g"));
        System.out.println("Concatenation of s2 and s = " + s2.concat(s));

        String s3 = "java";
        String s4 = "Java";

        System.out.println("s3 compared to s4 = " + s3.compareTo(s4));
        System.out.println("s3 compared to s4 (ignore case) = " + s3.compareToIgnoreCase(s4));

        System.out.println("Replacing 'is' with 'was' in s2 = " + s2.replace("is", "was"));
        System.out.println("Replacing first 'g' with 's' in s2 = " + s2.replaceFirst("g", "s"));
        System.out.println("Replacing all 'g' with 's' in s2 = " + s2.replaceAll("g", "s"));
    }
}
