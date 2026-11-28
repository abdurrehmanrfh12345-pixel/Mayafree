package defpackage;

/* renamed from: oO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6312oO1 extends AbstractC6103nY2 {
    public final C8811yO1 a;
    public final String b;
    public final int c;

    public C6312oO1(C8811yO1 c8811yO1, String str, int i) {
        this.a = c8811yO1;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6312oO1)) {
            return false;
        }
        C6312oO1 c6312oO1 = (C6312oO1) obj;
        return TX2.b(this.a, c6312oO1.a) && TX2.b(this.b, c6312oO1.b) && this.c == c6312oO1.c;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return "Retire(task=" + this.a + ", outcome=" + this.b + ", notice=" + YK1.n(this.c) + ")";
    }
}
