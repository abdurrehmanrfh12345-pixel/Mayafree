package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public final class SC0 {
    public final long a;
    public final long b;
    public final XC0 c;
    public final double d;
    public final String e;
    public final long f;
    public final long g;
    public final String h;
    public final long i;

    public SC0(long j, long j2, XC0 xc0, double d, String str, long j3, long j4, String str2, long j5) {
        this.a = j;
        this.b = j2;
        this.c = xc0;
        this.d = d;
        this.e = str;
        this.f = j3;
        this.g = j4;
        this.h = str2;
        this.i = j5;
    }

    public static SC0 a(SC0 sc0, long j, long j2, int i) {
        long j3 = sc0.b;
        XC0 xc0 = sc0.c;
        double d = sc0.d;
        String str = sc0.e;
        long j4 = sc0.f;
        long j5 = sc0.g;
        String str2 = sc0.h;
        long j6 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? sc0.i : j2;
        sc0.getClass();
        return new SC0(j, j3, xc0, d, str, j4, j5, str2, j6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SC0)) {
            return false;
        }
        SC0 sc0 = (SC0) obj;
        return this.a == sc0.a && this.b == sc0.b && this.c == sc0.c && Double.compare(this.d, sc0.d) == 0 && TX2.b(this.e, sc0.e) && this.f == sc0.f && this.g == sc0.g && TX2.b(this.h, sc0.h) && this.i == sc0.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + AbstractC2628Zg2.i(YK1.b(this.g, YK1.b(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.g(this.d, (this.c.hashCode() + YK1.b(this.b, Long.hashCode(this.a) * 31, 31)) * 31, 31), this.e, 31), 31), 31), this.h, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KpiEntry(id=");
        sb.append(this.a);
        sb.append(", businessId=");
        sb.append(this.b);
        sb.append(", metric=");
        sb.append(this.c);
        sb.append(", value=");
        sb.append(this.d);
        sb.append(", channel=");
        sb.append(this.e);
        sb.append(", periodStart=");
        sb.append(this.f);
        sb.append(", periodEnd=");
        sb.append(this.g);
        sb.append(", source=");
        sb.append(this.h);
        sb.append(", enteredAt=");
        return AbstractC5894mj.h(this.i, ")", sb);
    }

    public /* synthetic */ SC0(long j, XC0 xc0, double d, String str, long j2, long j3, String str2) {
        this(0L, j, xc0, d, str, j2, j3, str2, 0L);
    }
}
