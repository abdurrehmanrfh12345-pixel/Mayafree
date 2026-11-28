package defpackage;

/* renamed from: oA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6254oA {
    public final boolean a;
    public final boolean b;
    public final KY1 c;
    public final int d;
    public final UY2 e;
    public final LY1 f;

    public /* synthetic */ C6254oA() {
        this(false, false, null, -1, null, null);
    }

    public static C6254oA a(C6254oA c6254oA, boolean z, boolean z2, KY1 ky1, int i, UY2 uy2, LY1 ly1, int i2) {
        if ((i2 & 1) != 0) {
            z = c6254oA.a;
        }
        boolean z3 = z;
        if ((i2 & 2) != 0) {
            z2 = c6254oA.b;
        }
        boolean z4 = z2;
        if ((i2 & 4) != 0) {
            ky1 = c6254oA.c;
        }
        KY1 ky12 = ky1;
        if ((i2 & 8) != 0) {
            i = c6254oA.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            uy2 = c6254oA.e;
        }
        UY2 uy22 = uy2;
        if ((i2 & 32) != 0) {
            ly1 = c6254oA.f;
        }
        c6254oA.getClass();
        return new C6254oA(z3, z4, ky12, i3, uy22, ly1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6254oA)) {
            return false;
        }
        C6254oA c6254oA = (C6254oA) obj;
        return this.a == c6254oA.a && this.b == c6254oA.b && TX2.b(this.c, c6254oA.c) && this.d == c6254oA.d && TX2.b(this.e, c6254oA.e) && TX2.b(this.f, c6254oA.f);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b);
        KY1 ky1 = this.c;
        int d = IB0.d(this.d, (h + (ky1 == null ? 0 : ky1.hashCode())) * 31, 31);
        UY2 uy2 = this.e;
        int hashCode = (d + (uy2 == null ? 0 : uy2.hashCode())) * 31;
        LY1 ly1 = this.f;
        return hashCode + (ly1 != null ? ly1.hashCode() : 0);
    }

    public final String toString() {
        return "Ui(sending=" + this.a + ", thinking=" + this.b + ", suggestion=" + this.c + ", suggestionAt=" + this.d + ", error=" + this.e + ", anim=" + this.f + ")";
    }

    public C6254oA(boolean z, boolean z2, KY1 ky1, int i, UY2 uy2, LY1 ly1) {
        this.a = z;
        this.b = z2;
        this.c = ky1;
        this.d = i;
        this.e = uy2;
        this.f = ly1;
    }
}
