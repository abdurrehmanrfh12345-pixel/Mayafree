package defpackage;

/* renamed from: Xk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2436Xk2 {
    public final C2332Wk2 a;
    public GD0 b = null;
    public GD0 c;

    public C2436Xk2(C2332Wk2 c2332Wk2, GD0 gd0) {
        this.a = c2332Wk2;
        this.c = gd0;
    }

    public final long a(long j) {
        WF1 wf1;
        GD0 gd0 = this.b;
        WF1 wf12 = WF1.e;
        if (gd0 != null) {
            if (gd0.I()) {
                GD0 gd02 = this.c;
                wf1 = gd02 != null ? gd02.N(gd0, true) : null;
            } else {
                wf1 = wf12;
            }
            if (wf1 != null) {
                wf12 = wf1;
            }
        }
        float e = C7891ui1.e(j);
        float f = wf12.a;
        if (e >= f) {
            float e2 = C7891ui1.e(j);
            f = wf12.c;
            if (e2 <= f) {
                f = C7891ui1.e(j);
            }
        }
        float f2 = C7891ui1.f(j);
        float f3 = wf12.b;
        if (f2 >= f3) {
            float f4 = C7891ui1.f(j);
            f3 = wf12.d;
            if (f4 <= f3) {
                f3 = C7891ui1.f(j);
            }
        }
        return HO2.a(f, f3);
    }

    public final int b(long j, boolean z) {
        if (z) {
            j = a(j);
        }
        return this.a.b.e(d(j));
    }

    public final boolean c(long j) {
        long d = d(a(j));
        float f = C7891ui1.f(d);
        C2332Wk2 c2332Wk2 = this.a;
        int c = c2332Wk2.b.c(f);
        return C7891ui1.e(d) >= c2332Wk2.g(c) && C7891ui1.e(d) <= c2332Wk2.h(c);
    }

    public final long d(long j) {
        GD0 gd0;
        GD0 gd02 = this.b;
        if (gd02 == null) {
            return j;
        }
        if (!gd02.I()) {
            gd02 = null;
        }
        if (gd02 == null || (gd0 = this.c) == null) {
            return j;
        }
        GD0 gd03 = gd0.I() ? gd0 : null;
        return gd03 == null ? j : gd02.t(gd03, j);
    }

    public final long e(long j) {
        GD0 gd0;
        GD0 gd02 = this.b;
        if (gd02 == null) {
            return j;
        }
        if (!gd02.I()) {
            gd02 = null;
        }
        if (gd02 == null || (gd0 = this.c) == null) {
            return j;
        }
        GD0 gd03 = gd0.I() ? gd0 : null;
        return gd03 == null ? j : gd03.t(gd02, j);
    }
}
