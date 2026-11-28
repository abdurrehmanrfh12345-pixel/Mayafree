package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class TM0 {
    public final boolean a;
    public final C8060vO0 b;
    public final boolean c;
    public final int d;
    public final int e;
    public final int f;
    public final long g;
    public final boolean h;
    public final List i;
    public final C5807mN0 j;
    public final long k;
    public final boolean l;
    public final C8310wO0 m;
    public final long n;

    public TM0(boolean z, C8060vO0 c8060vO0, boolean z2, int i, int i2, int i3, long j, boolean z3, List list, C5807mN0 c5807mN0, long j2, boolean z4, C8310wO0 c8310wO0, long j3) {
        this.a = z;
        this.b = c8060vO0;
        this.c = z2;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = j;
        this.h = z3;
        this.i = list;
        this.j = c5807mN0;
        this.k = j2;
        this.l = z4;
        this.m = c8310wO0;
        this.n = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TM0)) {
            return false;
        }
        TM0 tm0 = (TM0) obj;
        return this.a == tm0.a && TX2.b(this.b, tm0.b) && this.c == tm0.c && this.d == tm0.d && this.e == tm0.e && this.f == tm0.f && this.g == tm0.g && this.h == tm0.h && TX2.b(this.i, tm0.i) && TX2.b(this.j, tm0.j) && this.k == tm0.k && this.l == tm0.l && TX2.b(this.m, tm0.m) && this.n == tm0.n;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.a) * 31;
        C8060vO0 c8060vO0 = this.b;
        int d = AbstractC8232w42.d(this.i, AbstractC2628Zg2.h(YK1.b(this.g, IB0.d(this.f, IB0.d(this.e, IB0.d(this.d, AbstractC2628Zg2.h((hashCode + (c8060vO0 == null ? 0 : c8060vO0.hashCode())) * 31, 31, this.c), 31), 31), 31), 31), 31, this.h), 31);
        C5807mN0 c5807mN0 = this.j;
        return Long.hashCode(this.n) + ((this.m.hashCode() + AbstractC2628Zg2.h(YK1.b(this.k, (d + (c5807mN0 != null ? c5807mN0.hashCode() : 0)) * 31, 31), 31, this.l)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(loaded=");
        sb.append(this.a);
        sb.append(", game=");
        sb.append(this.b);
        sb.append(", active=");
        sb.append(this.c);
        sb.append(", human=");
        sb.append(this.d);
        sb.append(", dice=");
        sb.append(this.e);
        sb.append(", diceSeat=");
        sb.append(this.f);
        sb.append(", diceId=");
        sb.append(this.g);
        sb.append(", awaitingMove=");
        sb.append(this.h);
        sb.append(", legal=");
        sb.append(this.i);
        sb.append(", last=");
        sb.append(this.j);
        sb.append(", lastId=");
        sb.append(this.k);
        sb.append(", busy=");
        sb.append(this.l);
        sb.append(", stats=");
        sb.append(this.m);
        sb.append(", version=");
        return AbstractC5894mj.h(this.n, ")", sb);
    }
}
