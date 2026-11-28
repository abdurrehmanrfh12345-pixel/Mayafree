package defpackage;

/* renamed from: bM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3049bM1 {
    public final int a;
    public final int b;
    public final KY1 c;
    public final boolean d;
    public final MY1 e;

    public C3049bM1(int i, int i2, KY1 ky1, boolean z, MY1 my1) {
        this.a = i;
        this.b = i2;
        this.c = ky1;
        this.d = z;
        this.e = my1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3049bM1)) {
            return false;
        }
        C3049bM1 c3049bM1 = (C3049bM1) obj;
        return this.a == c3049bM1.a && this.b == c3049bM1.b && TX2.b(this.c, c3049bM1.c) && this.d == c3049bM1.d && TX2.b(this.e, c3049bM1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.h((this.c.hashCode() + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "RoomShot(seq=" + this.a + ", seat=" + this.b + ", shot=" + this.c + ", byMaya=" + this.d + ", report=" + this.e + ")";
    }
}
