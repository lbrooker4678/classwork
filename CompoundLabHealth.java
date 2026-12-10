public class CompoundLabHealth {
    public static void main(String[] args) {
        int hp = 5;
        int damage = hp++;
        System.out.println("Initial health: " + hp);
        while (hp>0) {
            hp -= damage * 2;
            System.out.println("final health:" + hp);
        }
    }
}