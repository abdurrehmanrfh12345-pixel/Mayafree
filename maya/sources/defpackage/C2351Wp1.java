package defpackage;

/* renamed from: Wp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2351Wp1 {
    public final int a;
    public final int b;
    public final long c;
    public final C1189Lk2 d;
    public final C0196Bw1 e;
    public final LI0 f;
    public final int g;
    public final int h;
    public final C3901el2 i;

    public C2351Wp1(int i, int i2, long j, C1189Lk2 c1189Lk2, C0196Bw1 c0196Bw1, LI0 li0, int i3, int i4, C3901el2 c3901el2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = c1189Lk2;
        this.e = c0196Bw1;
        this.f = li0;
        this.g = i3;
        this.h = i4;
        this.i = c3901el2;
        if (C7404sl2.a(j, C7404sl2.c) || C7404sl2.c(j) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + C7404sl2.c(j) + ')').toString());
    }

    public final C2351Wp1 a(C2351Wp1 c2351Wp1) {
        if (c2351Wp1 == null) {
            return this;
        }
        return AbstractC2455Xp1.a(this, c2351Wp1.a, c2351Wp1.b, c2351Wp1.c, c2351Wp1.d, c2351Wp1.e, c2351Wp1.f, c2351Wp1.g, c2351Wp1.h, c2351Wp1.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2351Wp1)) {
            return false;
        }
        C2351Wp1 c2351Wp1 = (C2351Wp1) obj;
        return C1496Oj2.b(this.a, c2351Wp1.a) && C2536Yj2.a(this.b, c2351Wp1.b) && C7404sl2.a(this.c, c2351Wp1.c) && TX2.b(this.d, c2351Wp1.d) && TX2.b(this.e, c2351Wp1.e) && TX2.b(this.f, c2351Wp1.f) && this.g == c2351Wp1.g && C8180vs0.a(this.h, c2351Wp1.h) && TX2.b(this.i, c2351Wp1.i);
    }

    public final int hashCode() {
        int d = IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
        C7654tl2[] c7654tl2Arr = C7404sl2.b;
        int b = YK1.b(this.c, d, 31);
        C1189Lk2 c1189Lk2 = this.d;
        int hashCode = (b + (c1189Lk2 != null ? c1189Lk2.hashCode() : 0)) * 31;
        C0196Bw1 c0196Bw1 = this.e;
        int hashCode2 = (hashCode + (c0196Bw1 != null ? c0196Bw1.hashCode() : 0)) * 31;
        LI0 li0 = this.f;
        int d2 = IB0.d(this.h, IB0.d(this.g, (hashCode2 + (li0 != null ? li0.hashCode() : 0)) * 31, 31), 31);
        C3901el2 c3901el2 = this.i;
        return d2 + (c3901el2 != null ? c3901el2.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) C1496Oj2.c(this.a)) + ", textDirection=" + ((Object) C2536Yj2.b(this.b)) + ", lineHeight=" + ((Object) C7404sl2.d(this.c)) + ", textIndent=" + this.d + ", platformStyle=" + this.e + ", lineHeightStyle=" + this.f + ", lineBreak=" + ((Object) II0.a(this.g)) + ", hyphens=" + ((Object) C8180vs0.b(this.h)) + ", textMotion=" + this.i + ')';
    }
}
