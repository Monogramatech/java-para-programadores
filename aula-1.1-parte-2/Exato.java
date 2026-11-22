public class Exato {
    public static void main(String[] args) {
        int x = Integer.MAX_VALUE;
        int y = Math.addExact(x, 1);
        System.out.println(y);
    }
}
