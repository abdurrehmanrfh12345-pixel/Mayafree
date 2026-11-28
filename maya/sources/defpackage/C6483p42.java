package defpackage;

/* renamed from: p42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6483p42 extends AbstractC2961b03 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final C0740Hc1 f;
    public final C3857ea2 g;
    public final boolean h;

    public C6483p42(String str, int i, String str2, String str3, String str4, C0740Hc1 c0740Hc1, C3857ea2 c3857ea2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = c0740Hc1;
        this.g = c3857ea2;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6483p42)) {
            return false;
        }
        C6483p42 c6483p42 = (C6483p42) obj;
        return TX2.b(this.a, c6483p42.a) && this.b == c6483p42.b && TX2.b(this.c, c6483p42.c) && TX2.b(this.d, c6483p42.d) && TX2.b(this.e, c6483p42.e) && TX2.b(this.f, c6483p42.f) && TX2.b(this.g, c6483p42.g) && this.h == c6483p42.h;
    }

    public final int f() {
        return this.b;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31), this.e, 31);
        C0740Hc1 c0740Hc1 = this.f;
        return Boolean.hashCode(this.h) + ((this.g.hashCode() + ((i + (c0740Hc1 == null ? 0 : c0740Hc1.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(roomId=");
        sb.append(this.a);
        sb.append(", seq=");
        sb.append(this.b);
        sb.append(", moveJson=");
        sb.append(this.c);
        sb.append(", hash=");
        sb.append(this.d);
        sb.append(", turn=");
        sb.append(this.e);
        sb.append(", end=");
        sb.append(this.f);
        sb.append(", step=");
        sb.append(this.g);
        sb.append(", byMaya=");
        return YK1.c(sb, this.h, ")");
    }
}
