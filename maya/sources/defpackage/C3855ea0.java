package defpackage;

/* renamed from: ea0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3855ea0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    public C3855ea0(int i, int i2, int i3, long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3855ea0)) {
            return false;
        }
        C3855ea0 c3855ea0 = (C3855ea0) obj;
        return TX2.b(this.a, c3855ea0.a) && TX2.b(this.b, c3855ea0.b) && this.c == c3855ea0.c && this.d == c3855ea0.d && this.e == c3855ea0.e && this.f == c3855ea0.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + YK1.b(this.e, IB0.d(this.d, IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FetchFacts(requestedUrl=");
        sb.append(this.a);
        sb.append(", finalUrl=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", bytes=");
        sb.append(this.d);
        sb.append(", millis=");
        sb.append(this.e);
        sb.append(", redirects=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
