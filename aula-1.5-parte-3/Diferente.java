public class Diferente {
    public static void main(String[] args) {
        String a = "java";
        String c = new String("java");
        System.out.println(a != c);
        System.out.println(!a.equals(c));
    }
}
