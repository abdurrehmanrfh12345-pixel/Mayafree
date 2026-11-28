package defpackage;

/* renamed from: Kv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1126Kv extends AbstractC4100fY2 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int g;

    public C1126Kv(String str, String str2, String str3, long j, long j2, boolean z, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.g = i;
    }

    public static C1126Kv b(C1126Kv c1126Kv, long j, boolean z, int i, int i2) {
        String str = c1126Kv.a;
        String str2 = c1126Kv.b;
        String str3 = c1126Kv.c;
        long j2 = c1126Kv.d;
        if ((i2 & 16) != 0) {
            j = c1126Kv.e;
        }
        long j3 = j;
        if ((i2 & 32) != 0) {
            z = c1126Kv.f;
        }
        boolean z2 = z;
        if ((i2 & 64) != 0) {
            i = c1126Kv.g;
        }
        c1126Kv.getClass();
        return new C1126Kv(str, str2, str3, j2, j3, z2, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126Kv)) {
            return false;
        }
        C1126Kv c1126Kv = (C1126Kv) obj;
        return TX2.b(this.a, c1126Kv.a) && TX2.b(this.b, c1126Kv.b) && TX2.b(this.c, c1126Kv.c) && this.d == c1126Kv.d && this.e == c1126Kv.e && this.f == c1126Kv.f && this.g == c1126Kv.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + AbstractC2628Zg2.h(YK1.b(this.e, YK1.b(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Inviting(callId=");
        sb.append(this.a);
        sb.append(", mode=");
        sb.append(this.b);
        sb.append(", platform=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", lastInviteAt=");
        sb.append(this.e);
        sb.append(", waiting=");
        sb.append(this.f);
        sb.append(", etaSec=");
        return AbstractC5894mj.m(sb, this.g, ")");
    }
}
