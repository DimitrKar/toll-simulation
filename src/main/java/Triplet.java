/**
 * 
 * Triplet
 * @param <A>
 * @param <B>
 * @param <C>
 */
public class Triplet<A, B, C> {
    private A a;
    private B b;
    private C c;

    public Triplet(A a, B b, C c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public A first() {
        return a;
    }

    public B second() {
        return b;
    }

    public C third() {
        return c;
    }
}