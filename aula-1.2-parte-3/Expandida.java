public class Expandida {
    public static void main(String[] args) {
        Integer boxed = Integer.valueOf(10);
        int unboxed = boxed.intValue();
        System.out.println(boxed + unboxed);
    }
}
