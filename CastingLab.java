public class CastingLab {
    public static void main(String[] args) {
        System.out.println(5 / 2);
System.out.println(5.0 / 2);
System.out.println(7 / 2.0);
System.out.println((int) 9.99);
System.out.println((int) (5.0 / 2));
System.out.println("lines A and B");
System.out.println((int) (Math.random() * 6) + 1);   // line A
System.out.println((int) Math.random() * 6 + 1);     // line B
double s1 = 7, s2 = 8, s3 = 10;
double average = (s1 + s2 + s3) / 3;
System.out.println("Average score: " + average);

int hp = 8;
double d = hp;        // int -> double: does this need anything?
System.out.println(d);

double ratio = 0.75;
//int copy = ratio;  // uncomment this line. What does the compiler say?
int copy = (int) ratio;   // double -> int: why is a cast required here?
System.out.println(copy);

System.out.println((int) (Math.random() * 10 + 1));
System.out.println(3 + 4 + "");
System.out.println("" + 3 + 4);
System.out.println((double) 3 / 4 + (double) 5);

} 
}