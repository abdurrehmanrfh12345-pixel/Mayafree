package defpackage;

/* renamed from: Zt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2678Zt0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final String g;
    public final long h;
    public final long i;
    public final String j;
    public final String k;

    public C2678Zt0(String str, String str2, String str3, String str4, int i, int i2, String str5, long j, long j2, String str6, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = i2;
        this.g = str5;
        this.h = j;
        this.i = j2;
        this.j = str6;
        this.k = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2678Zt0)) {
            return false;
        }
        C2678Zt0 c2678Zt0 = (C2678Zt0) obj;
        return TX2.b(this.a, c2678Zt0.a) && TX2.b(this.b, c2678Zt0.b) && TX2.b(this.c, c2678Zt0.c) && TX2.b(this.d, c2678Zt0.d) && this.e == c2678Zt0.e && this.f == c2678Zt0.f && TX2.b(this.g, c2678Zt0.g) && this.h == c2678Zt0.h && this.i == c2678Zt0.i && TX2.b(this.j, c2678Zt0.j) && TX2.b(this.k, c2678Zt0.k);
    }

    public final int hashCode() {
        return this.k.hashCode() + AbstractC2628Zg2.i(YK1.b(this.i, YK1.b(this.h, AbstractC2628Zg2.i(IB0.d(this.f, IB0.d(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), this.g, 31), 31), 31), this.j, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(id=");
        sb.append(this.a);
        sb.append(", location=");
        sb.append(this.b);
        sb.append(", prompt=");
        sb.append(this.c);
        sb.append(", sizeLabel=");
        sb.append(this.d);
        sb.append(", width=");
        sb.append(this.e);
        sb.append(", height=");
        sb.append(this.f);
        sb.append(", source=");
        sb.append(this.g);
        sb.append(", createdAt=");
        sb.append(this.h);
        sb.append(", expiresAt=");
        sb.append(this.i);
        sb.append(", relayId=");
        sb.append(this.j);
        sb.append(", requestId=");
        return AbstractC6454oy.g(sb, this.k, ")");
    }
}
