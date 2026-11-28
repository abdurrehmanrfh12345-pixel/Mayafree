package defpackage;

/* renamed from: Cz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0310Cz {
    public final KY1 a;
    public final KY1 b;
    public final int c;
    public final MY1 d;
    public final int e;
    public final int f;
    public final int g;

    public C0310Cz(KY1 ky1, KY1 ky12, int i, MY1 my1, int i2, int i3, int i4) {
        this.a = ky1;
        this.b = ky12;
        this.c = i;
        this.d = my1;
        this.e = i2;
        this.f = i3;
        this.g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0310Cz)) {
            return false;
        }
        C0310Cz c0310Cz = (C0310Cz) obj;
        return TX2.b(this.a, c0310Cz.a) && TX2.b(this.b, c0310Cz.b) && this.c == c0310Cz.c && TX2.b(this.d, c0310Cz.d) && this.e == c0310Cz.e && this.f == c0310Cz.f && this.g == c0310Cz.g;
    }

    public final int hashCode() {
        int d = IB0.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
        MY1 my1 = this.d;
        return Integer.hashCode(this.g) + IB0.d(this.f, IB0.d(this.e, (d + (my1 == null ? 0 : my1.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Choice(shot=");
        sb.append(this.a);
        sb.append(", planned=");
        sb.append(this.b);
        sb.append(", score=");
        sb.append(this.c);
        sb.append(", report=");
        sb.append(this.d);
        sb.append(", target=");
        sb.append(this.e);
        sb.append(", pocket=");
        sb.append(this.f);
        sb.append(", tried=");
        return AbstractC5894mj.m(sb, this.g, ")");
    }
}
