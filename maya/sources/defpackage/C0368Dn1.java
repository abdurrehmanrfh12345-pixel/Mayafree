package defpackage;

/* renamed from: Dn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0368Dn1 {
    public static final C0368Dn1 d = new C0368Dn1(0.35f, 40, 12);
    public static final C0368Dn1 e = new C0368Dn1(0.3f, 32, 10);
    public final int a;
    public final int b;
    public final float c;

    public C0368Dn1(float f, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0368Dn1)) {
            return false;
        }
        C0368Dn1 c0368Dn1 = (C0368Dn1) obj;
        return this.a == c0368Dn1.a && this.b == c0368Dn1.b && Float.compare(this.c, c0368Dn1.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC2628Zg2.h(IB0.d(2, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, false);
    }

    public final String toString() {
        return "OrbQuality(marchSteps=" + this.a + ", interiorSteps=" + this.b + ", octaves=2, chroma=false, renderScale=" + this.c + ")";
    }
}
