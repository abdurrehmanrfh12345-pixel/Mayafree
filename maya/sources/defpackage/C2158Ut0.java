package defpackage;

/* renamed from: Ut0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2158Ut0 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final long h;

    public /* synthetic */ C2158Ut0(int i, int i2, String str, String str2, String str3) {
        this(str, str2, i, i2, str3, "", "", 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2158Ut0)) {
            return false;
        }
        C2158Ut0 c2158Ut0 = (C2158Ut0) obj;
        return TX2.b(this.a, c2158Ut0.a) && TX2.b(this.b, c2158Ut0.b) && this.c == c2158Ut0.c && this.d == c2158Ut0.d && TX2.b(this.e, c2158Ut0.e) && TX2.b(this.f, c2158Ut0.f) && TX2.b(this.g, c2158Ut0.g) && this.h == c2158Ut0.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.d, IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Made(prompt=");
        sb.append(this.a);
        sb.append(", sizeLabel=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", source=");
        sb.append(this.e);
        sb.append(", relayId=");
        sb.append(this.f);
        sb.append(", requestId=");
        sb.append(this.g);
        sb.append(", relayExpiresAt=");
        return AbstractC5894mj.h(this.h, ")", sb);
    }

    public C2158Ut0(String str, String str2, int i, int i2, String str3, String str4, String str5, long j) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = j;
    }
}
