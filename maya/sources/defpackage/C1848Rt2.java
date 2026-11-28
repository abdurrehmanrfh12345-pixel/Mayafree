package defpackage;

/* renamed from: Rt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1848Rt2 implements InterfaceC2368Wt2 {
    public final String a;
    public final int b;
    public final String c;

    public C1848Rt2(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1848Rt2)) {
            return false;
        }
        C1848Rt2 c1848Rt2 = (C1848Rt2) obj;
        return TX2.b(this.a, c1848Rt2.a) && this.b == c1848Rt2.b && TX2.b(this.c, c1848Rt2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Accepted(url=");
        sb.append(this.a);
        sb.append(", files=");
        sb.append(this.b);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
