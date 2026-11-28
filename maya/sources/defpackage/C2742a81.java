package defpackage;

/* renamed from: a81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2742a81 {
    public final O71 a;
    public final double b;
    public final double c;

    public C2742a81(O71 o71, double d, double d2) {
        this.a = o71;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2742a81)) {
            return false;
        }
        C2742a81 c2742a81 = (C2742a81) obj;
        return TX2.b(this.a, c2742a81.a) && Double.compare(this.b, c2742a81.b) == 0 && Double.compare(this.c, c2742a81.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + AbstractC2628Zg2.g(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Hit(entry=" + this.a + ", overlap=" + this.b + ", score=" + this.c + ")";
    }
}
