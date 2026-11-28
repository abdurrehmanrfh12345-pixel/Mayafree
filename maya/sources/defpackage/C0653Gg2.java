package defpackage;

/* renamed from: Gg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0653Gg2 {
    public final int a;
    public final int b;
    public final C0757Hg2 c;

    public C0653Gg2(int i, int i2, C0757Hg2 c0757Hg2) {
        this.a = i;
        this.b = i2;
        this.c = c0757Hg2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0653Gg2)) {
            return false;
        }
        C0653Gg2 c0653Gg2 = (C0653Gg2) obj;
        return this.a == c0653Gg2.a && this.b == c0653Gg2.b && TX2.b(this.c, c0653Gg2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Span(start=" + this.a + ", end=" + this.b + ", style=" + this.c + ")";
    }
}
