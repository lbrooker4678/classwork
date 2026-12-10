public class CompoundLab {
    public static void main(String[] args) {
int gold = 1;
int rooms = 0;
while (gold > 0) {
    gold *= 2;
    rooms++;
    System.out.println(rooms + ": " + gold);
    if (rooms == 40) {
        System.out.println("Gold after 40 rooms: " + gold);
        break;
    }
    
}
}
}
