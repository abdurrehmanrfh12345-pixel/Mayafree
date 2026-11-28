package defpackage;

/* renamed from: aB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2752aB extends AbstractC3253cB {
    public final C6758qB a;
    public final MY1 b;
    public final XO c;

    public C2752aB(C6758qB c6758qB, MY1 my1, XO xo) {
        this.a = c6758qB;
        this.b = my1;
        this.c = xo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2752aB)) {
            return false;
        }
        C2752aB c2752aB = (C2752aB) obj;
        return TX2.b(this.a, c2752aB.a) && TX2.b(this.b, c2752aB.b) && TX2.b(this.c, c2752aB.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Played(after=" + this.a + ", report=" + this.b + ", sim=" + this.c + ")";
    }
}
