package week3.stringtut;

public class stringex1 {
    public static void main(String[] args) {
        String a = "sai";
        String b = new String("sai");
        String c = new String("sai");

        System.out.println(a);
    }
}
/* string is immutable it creates new object
2 ways to create obj

1) string lateral-scp new heap
2)new keyword

==cheks address reference
.equals checks content value

when string created with new keyword it has 2 things
1) first it checks wether the name is present in scp or not
if not it will create name in scp then it will create in heap
2)has same connection with scp
.intern() -> gives reference of scp addres
 */
