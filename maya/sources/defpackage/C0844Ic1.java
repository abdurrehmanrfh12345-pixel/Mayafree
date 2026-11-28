package defpackage;

/* renamed from: Ic1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0844Ic1 {
    public final int a;
    public final int b;
    public final String c;
    public final EnumC0636Gc1 d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;

    public C0844Ic1(int i, int i2, String str, EnumC0636Gc1 enumC0636Gc1, int i3, String str2, String str3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = enumC0636Gc1;
        this.e = i3;
        this.f = str2;
        this.g = str3;
        this.h = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0844Ic1)) {
            return false;
        }
        C0844Ic1 c0844Ic1 = (C0844Ic1) obj;
        return this.a == c0844Ic1.a && this.b == c0844Ic1.b && TX2.b(this.c, c0844Ic1.c) && this.d == c0844Ic1.d && this.e == c0844Ic1.e && TX2.b(this.f, c0844Ic1.f) && TX2.b(this.g, c0844Ic1.g) && this.h == c0844Ic1.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.e, (this.d.hashCode() + AbstractC2628Zg2.i(IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31)) * 31, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveReview(ply=");
        sb.append(this.a);
        sb.append(", mover=");
        sb.append(this.b);
        sb.append(", san=");
        sb.append(this.c);
        sb.append(", classification=");
        sb.append(this.d);
        sb.append(", lossCp=");
        sb.append(this.e);
        sb.append(", bestSan=");
        sb.append(this.f);
        sb.append(", bestUci=");
        sb.append(this.g);
        sb.append(", evalBefore=");
        return AbstractC5894mj.m(sb, this.h, ")");
    }
}
