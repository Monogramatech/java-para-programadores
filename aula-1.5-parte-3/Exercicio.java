public class Exercicio {
    public static void main(String[] args) {
        String a = "java";
        String b = "java";
        System.out.println(a == b);
        String c = new String("java");
        System.out.println(a == c);
        System.out.println(a.equals(c));
    }
}
