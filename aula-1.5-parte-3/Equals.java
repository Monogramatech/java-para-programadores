public class Equals {
    public static void main(String[] args) {
        String a = "java";
        String c = new String("java");
        String parte = "ja";
        String b = parte + "va";
        System.out.println(a.equals(c));
        System.out.println(a.equals(b));
    }
}
