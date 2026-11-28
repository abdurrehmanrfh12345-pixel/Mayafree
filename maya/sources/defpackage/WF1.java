package defpackage;

/* loaded from: classes.dex */
public final class WF1 {
    public static final WF1 e = new WF1(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public WF1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static WF1 b(WF1 wf1, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = wf1.a;
        }
        if ((i & 4) != 0) {
            f2 = wf1.c;
        }
        if ((i & 8) != 0) {
            f3 = wf1.d;
        }
        return new WF1(f, wf1.b, f2, f3);
    }

    public final boolean a(long j) {
        return C7891ui1.e(j) >= this.a && C7891ui1.e(j) < this.c && C7891ui1.f(j) >= this.b && C7891ui1.f(j) < this.d;
    }

    public final long c() {
        return HO2.a((g() / 2.0f) + this.a, (d() / 2.0f) + this.b);
    }

    public final float d() {
        return this.d - this.b;
    }

    public final long e() {
        return KZ2.a(g(), d());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WF1)) {
            return false;
        }
        WF1 wf1 = (WF1) obj;
        return Float.compare(this.a, wf1.a) == 0 && Float.compare(this.b, wf1.b) == 0 && Float.compare(this.c, wf1.c) == 0 && Float.compare(this.d, wf1.d) == 0;
    }

    public final long f() {
        return HO2.a(this.a, this.b);
    }

    public final float g() {
        return this.c - this.a;
    }

    public final WF1 h(WF1 wf1) {
        return new WF1(Math.max(this.a, wf1.a), Math.max(this.b, wf1.b), Math.min(this.c, wf1.c), Math.min(this.d, wf1.d));
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean i() {
        return this.a >= this.c || this.b >= this.d;
    }

    public final boolean j(WF1 wf1) {
        return this.c > wf1.a && wf1.c > this.a && this.d > wf1.b && wf1.d > this.b;
    }

    public final WF1 k(float f, float f2) {
        return new WF1(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final WF1 l(long j) {
        return new WF1(C7891ui1.e(j) + this.a, C7891ui1.f(j) + this.b, C7891ui1.e(j) + this.c, C7891ui1.f(j) + this.d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC8078vS2.e(this.a) + ", " + AbstractC8078vS2.e(this.b) + ", " + AbstractC8078vS2.e(this.c) + ", " + AbstractC8078vS2.e(this.d) + ')';
    }
}
