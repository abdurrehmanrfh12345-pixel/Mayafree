package defpackage;

import java.util.Set;

/* renamed from: Pj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1597Pj {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final Set d;
    public final Set e;
    public final long f;
    public final int g;
    public final int h;
    public final long i;
    public final boolean j;
    public final boolean k;

    public C1597Pj(boolean z, boolean z2, Set set, Set set2, long j, int i, int i2, boolean z3, int i3) {
        boolean z4 = (i3 & 512) != 0;
        z3 = (i3 & 1024) != 0 ? false : z3;
        this.a = z;
        this.b = true;
        this.c = z2;
        this.d = set;
        this.e = set2;
        this.f = j;
        this.g = i;
        this.h = i2;
        this.i = 600000L;
        this.j = z4;
        this.k = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1597Pj)) {
            return false;
        }
        C1597Pj c1597Pj = (C1597Pj) obj;
        return this.a == c1597Pj.a && this.b == c1597Pj.b && this.c == c1597Pj.c && TX2.b(this.d, c1597Pj.d) && TX2.b(this.e, c1597Pj.e) && this.f == c1597Pj.f && this.g == c1597Pj.g && this.h == c1597Pj.h && this.i == c1597Pj.i && this.j == c1597Pj.j && this.k == c1597Pj.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + AbstractC2628Zg2.h(YK1.b(this.i, IB0.d(this.h, IB0.d(this.g, YK1.b(this.f, (this.e.hashCode() + ((this.d.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31)) * 31, 31), 31), 31), 31), 31, this.j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Config(enabled=");
        sb.append(this.a);
        sb.append(", licensed=");
        sb.append(this.b);
        sb.append(", onlyWhenAsleep=");
        sb.append(this.c);
        sb.append(", allowList=");
        sb.append(this.d);
        sb.append(", blockList=");
        sb.append(this.e);
        sb.append(", cooldownMs=");
        sb.append(this.f);
        sb.append(", maxPerChatPerDay=");
        sb.append(this.g);
        sb.append(", maxPerDay=");
        sb.append(this.h);
        sb.append(", maxAgeMs=");
        sb.append(this.i);
        sb.append(", weakSensitiveHolds=");
        sb.append(this.j);
        sb.append(", unsavedOnly=");
        return YK1.c(sb, this.k, ")");
    }
}
