package defpackage;

import java.util.List;

/* renamed from: mN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5807mN0 {
    public final int a;
    public final C5307kN0 b;
    public final int c;
    public final int d;
    public final List e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public C5807mN0(int i, C5307kN0 c5307kN0, int i2, int i3, List list, int i4, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = c5307kN0;
        this.c = i2;
        this.d = i3;
        this.e = list;
        this.f = i4;
        this.g = z;
        this.h = z2;
        this.i = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5807mN0)) {
            return false;
        }
        C5807mN0 c5807mN0 = (C5807mN0) obj;
        return this.a == c5807mN0.a && TX2.b(this.b, c5807mN0.b) && this.c == c5807mN0.c && this.d == c5807mN0.d && TX2.b(this.e, c5807mN0.e) && this.f == c5807mN0.f && this.g == c5807mN0.g && this.h == c5807mN0.h && this.i == c5807mN0.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(IB0.d(this.f, AbstractC8232w42.d(this.e, IB0.d(this.d, IB0.d(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31), 31), 31), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LudoPlayed(seat=");
        sb.append(this.a);
        sb.append(", move=");
        sb.append(this.b);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", to=");
        sb.append(this.d);
        sb.append(", captured=");
        sb.append(this.e);
        sb.append(", next=");
        sb.append(this.f);
        sb.append(", bonus=");
        sb.append(this.g);
        sb.append(", thirdSix=");
        sb.append(this.h);
        sb.append(", won=");
        return YK1.c(sb, this.i, ")");
    }
}
