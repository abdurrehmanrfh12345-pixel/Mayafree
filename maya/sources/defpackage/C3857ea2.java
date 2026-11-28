package defpackage;

import java.util.List;

/* renamed from: ea2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3857ea2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final A42 j;

    public C3857ea2(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, A42 a42) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = z;
        this.i = z2;
        this.j = a42;
    }

    public final List a() {
        return this.g != 1 ? H30.N : SK.q0(new C8704xy0(this.c + 1, this.d, 1));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3857ea2)) {
            return false;
        }
        C3857ea2 c3857ea2 = (C3857ea2) obj;
        return this.a == c3857ea2.a && this.b == c3857ea2.b && this.c == c3857ea2.c && this.d == c3857ea2.d && this.e == c3857ea2.e && this.f == c3857ea2.f && this.g == c3857ea2.g && this.h == c3857ea2.h && this.i == c3857ea2.i && TX2.b(this.j, c3857ea2.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC3637di0.i(this.g, AbstractC3637di0.i(this.f, IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(seat=");
        sb.append(this.a);
        sb.append(", roll=");
        sb.append(this.b);
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", landed=");
        sb.append(this.d);
        sb.append(", to=");
        sb.append(this.e);
        sb.append(", jump=");
        int i = this.f;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "SNAKE" : "LADDER" : "NONE");
        sb.append(", pass=");
        int i2 = this.g;
        sb.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? "null" : "THIRD_SIX" : "OVERSHOOT" : "NONE");
        sb.append(", again=");
        sb.append(this.h);
        sb.append(", won=");
        sb.append(this.i);
        sb.append(", after=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
