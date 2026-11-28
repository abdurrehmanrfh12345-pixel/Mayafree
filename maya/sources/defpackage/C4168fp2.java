package defpackage;

/* renamed from: fp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4168fp2 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final long h;

    public C4168fp2(long j, long j2, String str, String str2, String str3, String str4, String str5, long j3) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = j3;
    }

    public static C4168fp2 a(C4168fp2 c4168fp2, long j, long j2, long j3, int i) {
        long j4 = (i & 2) != 0 ? c4168fp2.b : j2;
        String str = c4168fp2.c;
        String str2 = c4168fp2.d;
        String str3 = c4168fp2.e;
        String str4 = c4168fp2.f;
        String str5 = c4168fp2.g;
        long j5 = (i & 128) != 0 ? c4168fp2.h : j3;
        c4168fp2.getClass();
        return new C4168fp2(j, j4, str, str2, str3, str4, str5, j5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4168fp2)) {
            return false;
        }
        C4168fp2 c4168fp2 = (C4168fp2) obj;
        return this.a == c4168fp2.a && this.b == c4168fp2.b && TX2.b(this.c, c4168fp2.c) && TX2.b(this.d, c4168fp2.d) && TX2.b(this.e, c4168fp2.e) && TX2.b(this.f, c4168fp2.f) && TX2.b(this.g, c4168fp2.g) && this.h == c4168fp2.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrendItem(id=");
        sb.append(this.a);
        sb.append(", businessId=");
        sb.append(this.b);
        sb.append(", topic=");
        sb.append(this.c);
        sb.append(", why=");
        sb.append(this.d);
        sb.append(", hook=");
        sb.append(this.e);
        sb.append(", format=");
        sb.append(this.f);
        sb.append(", source=");
        sb.append(this.g);
        sb.append(", fetchedAt=");
        return AbstractC5894mj.h(this.h, ")", sb);
    }
}
