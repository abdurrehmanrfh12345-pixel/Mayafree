package defpackage;

import java.util.List;

/* renamed from: mb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5863mb0 {
    public final long a;
    public final String b;
    public final List c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public C5863mb0(long j, String str, List list, String str2, String str3, String str4, long j2, int i, int i2, int i3, int i4) {
        this.a = j;
        this.b = str;
        this.c = list;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = j2;
        this.h = i;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5863mb0)) {
            return false;
        }
        C5863mb0 c5863mb0 = (C5863mb0) obj;
        return this.a == c5863mb0.a && TX2.b(this.b, c5863mb0.b) && TX2.b(this.c, c5863mb0.c) && TX2.b(this.d, c5863mb0.d) && TX2.b(this.e, c5863mb0.e) && TX2.b(this.f, c5863mb0.f) && this.g == c5863mb0.g && this.h == c5863mb0.h && this.i == c5863mb0.i && this.j == c5863mb0.j && this.k == c5863mb0.k;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + IB0.d(this.j, IB0.d(this.i, IB0.d(this.h, YK1.b(this.g, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), 31), this.d, 31), this.e, 31), this.f, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FinishedGame(id=");
        sb.append(this.a);
        sb.append(", pgn=");
        sb.append(this.b);
        sb.append(", moves=");
        sb.append(this.c);
        sb.append(", startFen=");
        sb.append(this.d);
        sb.append(", result=");
        sb.append(this.e);
        sb.append(", status=");
        sb.append(this.f);
        sb.append(", endedAt=");
        sb.append(this.g);
        sb.append(", userColour=");
        sb.append(this.h);
        sb.append(", herElo=");
        sb.append(this.i);
        sb.append(", ratingBefore=");
        sb.append(this.j);
        sb.append(", ratingAfter=");
        return AbstractC5894mj.m(sb, this.k, ")");
    }
}
