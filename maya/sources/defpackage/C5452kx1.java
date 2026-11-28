package defpackage;

/* renamed from: kx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5452kx1 extends AbstractC5952mx1 {
    public final String a;
    public final long b;
    public final C5756mA1 c;

    public C5452kx1(String str, long j, C5756mA1 c5756mA1) {
        this.a = str;
        this.b = j;
        this.c = c5756mA1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5452kx1)) {
            return false;
        }
        C5452kx1 c5452kx1 = (C5452kx1) obj;
        return TX2.b(this.a, c5452kx1.a) && this.b == c5452kx1.b && TX2.b(this.c, c5452kx1.c);
    }

    public final int hashCode() {
        int b = YK1.b(this.b, this.a.hashCode() * 31, 31);
        C5756mA1 c5756mA1 = this.c;
        return b + (c5756mA1 == null ? 0 : c5756mA1.hashCode());
    }

    public final String toString() {
        return "Token(token=" + this.a + ", ttlMs=" + this.b + ", me=" + this.c + ")";
    }
}
