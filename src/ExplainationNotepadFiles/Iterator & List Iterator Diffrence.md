#### Iterator \& List Iterator Diffrence



Java mein ListIterator, Iterator ka ek upgraded (child) interface hai jo sirf List collections (ArrayList, LinkedList, etc.) ke saath kaam karta hai aur tumhe aage-peeche dono taraf chalne, index dekhne, aur loop ke dauran elements add/replace/remove karne ki suvidha deta hai.



ListIterator ke extra kaam (jo Iterator mein nahi hote)



• Bidirectional traversal: hasPrevious() aur previous() se peeche bhi ja sakte ho (Iterator sirf next() se aage jata hai).

• Index info: nextIndex() aur previousIndex() se cursor ke aage-peeche ka index mil jata hai.

• Modify / Replace: set(e) se next() ya previous() se aaye last element ko badal sakte ho.

• Add during iteration: add(e) se current cursor position par naya element daal sakte ho.

• Remove: remove() bhi milta hai (wahi last returned element hatata hai).



Chhota sa example



java

List<String> names = new ArrayList<>(List.of("Rohit", "Rudra", "Abhishek"));

ListIterator<String> it = names.listIterator();



while (it.hasNext()) {

&#x20;   String name = it.next();

&#x20;   if (name.equals("Rudra")) {

&#x20;       it.set("Vaidik"); // replace

&#x20;       it.add("Karan");  // insert after cursor

&#x20;   }

}



while (it.hasPrevious()) {

&#x20;   System.out.println(it.previous()); // reverse traversal

}

Use code with caution.



Iterator vs ListIterator (quick check)



• Kahan chalta hai: Iterator List, Set wagaira par; ListIterator sirf List par (Set ya Map par nahi).

• Starting point: list.listIterator(index) se tum kisi specific index par bhi cursor start kar sakte ho.

• Extra notes: ListIterator ke set() aur add() ke liye pehle next()/previous() call hona zaroori hai (aur add() ke turant baad set()/remove() call nahi karte). Agar tumhe detail guide dekhni ho to Baeldung ka Iterator vs ListIterator guide ya GeeksforGeeks ka comparison kaam aa sakta hai.


Spliterator 


Java mein Spliterator (Split + Iterator) ek special interface hai (Java 8 se aaya) jo elements ko sirf ek-ek karke iterate hi nahi karta, balki data ko chhote hisson (chunks) mein tod kar alag-alag CPU threads par parallel process karne ki suvidha bhi deta hai.

Spliterator ka main kaam kya hai?

Normal Iterator ya ListIterator ek line mein ek-ek element padhte hain (sequential). Jab data bahut bada ho (jaise lakhon records), toh Spliterator us data ko beech se split (divide) karke alag-alag Spliterator objects bana deta hai, taaki multi-core processor par kaam tez ho sake. Java ki Streams API internally isi ka use karti hai.

Important Methods (Simple Hinglish mein)

• tryAdvance(Consumer action): Yeh hasNext() aur next() ka combo hai. Agar agla element hai toh uspe action perform karke true return karta hai, warna false.
• trySplit(): Yeh data ko do hisson mein baant deta hai aur naye hisse ka ek naya Spliterator return karta hai (taaki koi dusra thread us par kaam kar sake). Agar aur split nahi ho sakta toh null deta hai.
• estimateSize(): Batata hai ki abhi kitne elements bache hain (approx ya exact).
• characteristics(): Data ki properties batata hai (jaise ORDERED, DISTINCT, SORTED, SIZED, NONNULL wagaira).



Spliterator ko samajhne ka sabse aasaan tarika ek real-life example hai: maan lo tumhare paas 600 pages ki ek book scan karne ke liye hai. Agar tum akele karoge toh time lagega, isliye tum book ko beech se faad kar (split karke) aadhe pages apne dost ko de dete ho taaki dono saath mein kaam khatam kar sako.
Java mein Spliterator bilkul yahi kaam data ke saath karta hai.

Real-Life Code Example: Orders Process Karna

Is example mein hum 6 online orders ko 2 alag-alag parts mein baantenge aur dono ko alag threads (workers) se parallel mein process karwayenge.
java
import java.util.List;
import java.util.Spliterator;

public class SpliteratorDemo {
    public static void main(String[] args) {
        // 1. Hamare paas 6 orders ki list hai
        List<String> orders = List.of(
            "Order-101", "Order-102", "Order-103", 
            "Order-104", "Order-105", "Order-106"
        );

        // 2. Main Spliterator banaya (ispe abhi saare 6 orders hain)
        Spliterator<String> worker2 = orders.spliterator();

        // 3. trySplit() se list ko aadha tod kar worker1 ko de diya
        Spliterator<String> worker1 = worker2.trySplit();

        System.out.println("Worker 1 ke paas kitne orders hain: " + worker1.estimateSize()); // 3
        System.out.println("Worker 2 ke paas kitne orders hain: " + worker2.estimateSize()); // 3
        System.out.println("-----------------------------------");




