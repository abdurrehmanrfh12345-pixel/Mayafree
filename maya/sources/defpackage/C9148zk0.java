package defpackage;

/* renamed from: zk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9148zk0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;
    public final float i;
    public final float j;
    public final int k;
    public final String l;

    public C9148zk0(String str, String str2, String str3, String str4, long j, long j2, String str5, String str6, float f, float f2, int i, String str7) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = j2;
        this.g = str5;
        this.h = str6;
        this.i = f;
        this.j = f2;
        this.k = i;
        this.l = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9148zk0)) {
            return false;
        }
        C9148zk0 c9148zk0 = (C9148zk0) obj;
        return TX2.b(this.a, c9148zk0.a) && TX2.b(this.b, c9148zk0.b) && TX2.b(this.c, c9148zk0.c) && TX2.b(this.d, c9148zk0.d) && this.e == c9148zk0.e && this.f == c9148zk0.f && TX2.b(this.g, c9148zk0.g) && TX2.b(this.h, c9148zk0.h) && Float.compare(this.i, c9148zk0.i) == 0 && Float.compare(this.j, c9148zk0.j) == 0 && this.k == c9148zk0.k && TX2.b(this.l, c9148zk0.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + IB0.d(this.k, AbstractC3830eU.g(this.j, AbstractC3830eU.g(this.i, AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.f, YK1.b(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31), this.g, 31), this.h, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuardianModelInfo(id=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", file=");
        sb.append(this.c);
        sb.append(", cohort=");
        sb.append(this.d);
        sb.append(", bytes=");
        sb.append(this.e);
        sb.append(", cohortBytes=");
        sb.append(this.f);
        sb.append(", sha256=");
        sb.append(this.g);
        sb.append(", cohortSha256=");
        sb.append(this.h);
        sb.append(", logisticA=");
        sb.append(this.i);
        sb.append(", logisticB=");
        sb.append(this.j);
        sb.append(", windowSec=");
        sb.append(this.k);
        sb.append(", note=");
        return AbstractC6454oy.g(sb, this.l, ")");
    }
}
